package com.p1nero.crcore.entity.custom.ornn;

import com.asanginxst.epicfightx.registries.EFXItems;
import com.hm.efn.gameasset.EFNEnchantment;
import com.hm.efn.gameasset.EFNSkills;
import com.hm.efn.registries.EFNItem;
import com.p1nero.crcore.item.CRItems;
import com.p1nero.crcore.util.WorldUtils;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.ForgeRegistries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;
import yesman.epicfight.world.item.EpicFightItems;
import yesman.epicfight.world.item.SkillBookItem;

public class OrnnEntity extends PathfinderMob implements GeoEntity, Merchant {
    protected static final RawAnimation IDLE = RawAnimation.begin().thenLoop("idle");
    protected static final RawAnimation FORGE = RawAnimation.begin().thenPlay("forge");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private final int yRot = 0;

    @Nullable
    private Player tradingPlayer;
    private MerchantOffers offers = new MerchantOffers();

    public OrnnEntity(EntityType<? extends PathfinderMob> p_21683_, Level p_21684_) {
        super(p_21683_, p_21684_);
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float value) {
        if(FMLEnvironment.production) {
            return false;
        }
        if(source.getEntity() instanceof Player player && player.isCreative()) {
            player.displayClientMessage(Component.translatable("/summon " + ForgeRegistries.ENTITY_TYPES.getKey(this.getType())).withStyle(ChatFormatting.RED), false);
            this.discard();
        }
        return false;
    }

    @Override
    protected @NotNull InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        if (hand != InteractionHand.MAIN_HAND) {
            return InteractionResult.PASS;
        }
        initOffers();
        if (player instanceof ServerPlayer serverPlayer) {
            startTrade(serverPlayer);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public void tick() {
        super.tick();
        if(!level().isClientSide) {
            //2s播放一次
            if(tickCount % 40 == 0) {
                playForgeAnimation();
            }
            //播放后0.75s敲到
            if((tickCount - 15) % 40 == 0) {
                level().playSound(null, getX(), getY(), getZ(), SoundEvents.ANVIL_LAND, getSoundSource(), 1.0F, 1.0F);
            }

            if(tickCount % 100 == 0) {
                BlockPos myPos = this.getOnPos();
                if(myPos.getX() != WorldUtils.ORNN_POS.getX() || myPos.getZ() != WorldUtils.ORNN_POS.getZ()) {
                    this.setPos(new BlockPos(WorldUtils.ORNN_POS).getCenter());
                }
            }
        }
        //转头就好了
        setYBodyRot(yRot);
        setYRot(yRot);
    }

    public void playForgeAnimation() {
        this.triggerAnim("Controller", "forge");
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, this::deployAnimController));
        controllers.add(new AnimationController<>(this, "Controller", 0, state -> PlayState.CONTINUE)
                .triggerableAnim("forge", FORGE));
    }

    protected <E extends OrnnEntity> PlayState deployAnimController(final AnimationState<E> state) {
        return state.setAndContinue(IDLE);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    /**
     * 开始交易
     * 需要改变交易表则去重写 {@link #getOffers()}
     */
    public void startTrade(ServerPlayer serverPlayer){
        setTradingPlayer(serverPlayer);
        openTradingScreen(serverPlayer, Component.empty(), 1);
    }

    @Override
    public void setTradingPlayer(@Nullable Player player) {
        tradingPlayer = player;
    }

    @Nullable
    @Override
    public Player getTradingPlayer() {
        return tradingPlayer;
    }

    public void initOffers() {
        offers = new MerchantOffers();

        ItemStack guard = new ItemStack(Items.ENCHANTED_BOOK);
        EnchantmentHelper.setEnchantments(Map.of(EFNEnchantment.YAMATO_GUARD.get(), 1), guard);

        ItemStack scytheEnhance = new ItemStack(Items.ENCHANTED_BOOK);
        EnchantmentHelper.setEnchantments(Map.of(EFNEnchantment.SCYTHE_ENHANCE.get(), 1), scytheEnhance);

        ItemStack summonedSword = new ItemStack(Items.ENCHANTED_BOOK);
        EnchantmentHelper.setEnchantments(Map.of(EFNEnchantment.YAMATO_SUMMONED_SWORD.get(), 1), summonedSword);

        ItemStack judgementCutEnd = new ItemStack(Items.ENCHANTED_BOOK);
        EnchantmentHelper.setEnchantments(Map.of(EFNEnchantment.YAMATO_JUDGEMENT_CUT_END.get(), 1), judgementCutEnd);

        ItemStack heavyRain = new ItemStack(Items.ENCHANTED_BOOK);
        EnchantmentHelper.setEnchantments(Map.of(EFNEnchantment.YAMATO_HEAVY_RAIN.get(), 1), heavyRain);

        ItemStack doppelganger = new ItemStack(Items.ENCHANTED_BOOK);
        EnchantmentHelper.setEnchantments(Map.of(EFNEnchantment.YAMATO_DOPPELGANGER.get(), 1), doppelganger);

        ItemStack broad = new ItemStack(Items.ENCHANTED_BOOK);
        EnchantmentHelper.setEnchantments(Map.of(EFNEnchantment.BROAD_BLADE_ENHANCE.get(), 1), broad);

        ItemStack zansetsu = new ItemStack(EpicFightItems.SKILLBOOK.get());
        SkillBookItem.setContainingSkill(EFNSkills.ZANSETSU, zansetsu);

        ItemStack mortalBlade = new ItemStack(EpicFightItems.SKILLBOOK.get());
        SkillBookItem.setContainingSkill(EFNSkills.MORTAL_BLADE, mortalBlade);

        offers.add(new MerchantOffer(
                new ItemStack(CRItems.PROOF_OF_ADVENTURE.get(), 1),
                new ItemStack(EFXItems.ETERNAL_NIGHT_SCYTHE.get(), 1),
                142857, 0, 0.01f));
//        offers.add(new MerchantOffer(
//                new ItemStack(CRItems.PROOF_OF_ADVENTURE_PLUS.get(), 1),
//                broad,
//                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.FLAME_FRAGMENT.get(), 1),
                new ItemStack(CRItems.NETHERITE_FRAGMENT.get(), 1),
                guard,
                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.DESERT_FRAGMENT.get(), 1),
                new ItemStack(CRItems.ENDER_FRAGMENT.get(), 1),
                summonedSword,
                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.SOUL_FRAGMENT.get(), 1),
                doppelganger,
                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.STORM_FRAGMENT.get(), 1),
                new ItemStack(CRItems.ABYSS_FRAGMENT.get(), 1),
                judgementCutEnd,
                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.STORM_FRAGMENT.get(), 1),
                new ItemStack(CRItems.ABYSS_FRAGMENT.get(), 1),
                heavyRain,
                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.MECH_FRAGMENT.get(), 1),
                EFNItem.HF_MURASAMA.get().getDefaultInstance(),
                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.ANCIENT_ORACLE_FRAGMENT.get(), 1),
                zansetsu,
                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.ANCIENT_ORACLE_FRAGMENT.get(), 1),
                mortalBlade,
                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.RARE_ARTIFACT_TICKET.get(), 1),
                scytheEnhance,
                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.SOUL_FRAGMENT.get(), 1),
                new ItemStack(CRItems.RESET_SKILL_STONE.get(), 1),
                142857, 0, 0.01f));
        offers.add(new MerchantOffer(
                new ItemStack(CRItems.ANCIENT_ORACLE_FRAGMENT.get(), 1),
                new ItemStack(CRItems.ANCIENT_ORACLE_FRAGMENT.get(), 1),
                new ItemStack(CRItems.BOSS_RUSH_MANAGER.get(), 1),
                142857, 0, 0.01f));
    }

    @Override
    public @NotNull MerchantOffers getOffers() {
        return offers == null ? new MerchantOffers() : offers;
    }

    @Override
    public void overrideOffers(@NotNull MerchantOffers merchantOffers) {
    }

    @Override
    public void notifyTrade(@NotNull MerchantOffer merchantOffer) {
    }

    @Override
    public void notifyTradeUpdated(@NotNull ItemStack itemStack) {
    }

    @Override
    public int getVillagerXp() {
        return 0;
    }

    @Override
    public void overrideXp(int i) {
    }

    @Override
    public boolean showProgressBar() {
        return false;
    }

    @Override
    public @NotNull SoundEvent getNotifyTradeSound() {
        return SoundEvents.EXPERIENCE_ORB_PICKUP;
    }

    @Override
    public boolean isClientSide() {
        return level().isClientSide;
    }

    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        return false;
    }

    @Override
    public boolean isPushable() {
        return false;
    }

}
