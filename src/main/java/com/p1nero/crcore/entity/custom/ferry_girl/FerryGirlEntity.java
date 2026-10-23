package com.p1nero.crcore.entity.custom.ferry_girl;

import artifacts.item.ArtifactItem;
import com.p1nero.crcore.event.gameplay.PlayerEventListeners;
import com.p1nero.crcore.item.CRItems;
import com.p1nero.crcore.util.WorldUtils;
import java.util.List;
import net.blay09.mods.waystones.block.ModBlocks;
import net.genzyuro.uniqueaccessories.item.UAUniqueCurioItem;
import net.genzyuro.uniqueaccessories.registry.UAItems;
import net.magister.bookofdragons.item.ModItems;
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
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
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

public class FerryGirlEntity extends PathfinderMob implements GeoEntity, Merchant {
    protected static final RawAnimation IDLE = RawAnimation.begin().thenLoop("idle");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    @Nullable
    private Player tradingPlayer;
    private MerchantOffers offersArtifact = new MerchantOffers();
    private final List<Item> rareArtifactItems;

    public FerryGirlEntity(EntityType<? extends PathfinderMob> p_21683_, Level p_21684_) {
        super(p_21683_, p_21684_);
        rareArtifactItems = List.of(artifacts.registry.ModItems.CRYSTAL_HEART.get(),
                artifacts.registry.ModItems.FERAL_CLAWS.get(),
                artifacts.registry.ModItems.VAMPIRIC_GLOVE.get(),
                artifacts.registry.ModItems.POWER_GLOVE.get(),
                artifacts.registry.ModItems.NOVELTY_DRINKING_HAT.get(),
                artifacts.registry.ModItems.PLASTIC_DRINKING_HAT.get(),
                UAItems.SUN_STONE.get(),
                UAItems.MOON_STONE.get(),
                UAItems.HERO_EMBLEM.get(),
                UAItems.MASTER_NINJA_TABI.get(),
                UAItems.ENDER_LENS.get(),
                UAItems.SHINY_STONE.get());
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide) {
            if (tickCount % 100 == 0) {
                BlockPos myPos = this.getOnPos();
                if (myPos.getX() != WorldUtils.FERRY_GIRL_POS.getX() || myPos.getZ() != WorldUtils.FERRY_GIRL_POS.getZ()) {
                    this.setPos(new BlockPos(WorldUtils.FERRY_GIRL_POS).getCenter());
                }
            }

        }
    }

    private void initMerchant() {
        offersArtifact = new MerchantOffers();
        offersArtifact.add(new MerchantOffer(
                new ItemStack(Items.ENDER_PEARL, 1),
                new ItemStack(ModBlocks.waystone, 1),
                142857, 0, 0.02f));

        ForgeRegistries.ITEMS.getValues().forEach(item -> {
            if (PlayerEventListeners.illegalItems.contains(item)) {
                return;
            }
            if (item instanceof ArtifactItem || item instanceof UAUniqueCurioItem) {
                if (!rareArtifactItems.contains(item)) {
                    offersArtifact.add(new MerchantOffer(
                            new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                            new ItemStack(item, 1),
                            142857, 0, 0.02f));
                }
            }
        });
        rareArtifactItems.forEach(item -> {
            if (PlayerEventListeners.illegalItems.contains(item)) {
                return;
            }
            offersArtifact.add(new MerchantOffer(
                    new ItemStack(CRItems.RARE_ARTIFACT_TICKET.get(), 1),
                    new ItemStack(item, 1),
                    142857, 0, 0.02f));
        });
    }

    @Override
    public boolean hurt(@NotNull DamageSource damageSource, float p_21017_) {
        if(FMLEnvironment.production) {
            return false;
        }
        if (damageSource.getEntity() instanceof Player player && player.isCreative()) {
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
        if (player instanceof ServerPlayer serverPlayer) {
            initMerchant();
            startTrade(serverPlayer);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();

        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, Player.class, 8.0F));
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, this::deployAnimController));
    }

    protected <E extends FerryGirlEntity> PlayState deployAnimController(final AnimationState<E> state) {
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
    public void startTrade(ServerPlayer serverPlayer) {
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

    @Override
    public @NotNull MerchantOffers getOffers() {
        return offersArtifact == null ? new MerchantOffers() : offersArtifact;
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
