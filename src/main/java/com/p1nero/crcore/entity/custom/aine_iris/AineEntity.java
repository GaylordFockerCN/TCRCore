package com.p1nero.crcore.entity.custom.aine_iris;

import com.aetherteam.aether.block.AetherBlocks;
import com.p1nero.crcore.CRCoreMod;
import com.p1nero.crcore.item.CRItems;
import com.p1nero.crcore.util.WorldUtils;
import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;
import io.redspace.ironsspellbooks.api.spells.ISpellContainer;
import io.redspace.ironsspellbooks.registries.ItemRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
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

public class AineEntity extends PathfinderMob implements GeoEntity, Merchant {
    protected static final RawAnimation IDLE = RawAnimation.begin().thenLoop("idle");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private final ResourceLocation MP_DESC = ResourceLocation.fromNamespaceAndPath(CRCoreMod.MOD_ID, "textures/gui/mp_point.png");

    @Nullable
    private Player tradingPlayer;
    private MerchantOffers offers = new MerchantOffers();
    private MerchantOffers iceOffers = new MerchantOffers();
    private MerchantOffers fireOffers = new MerchantOffers();
    private MerchantOffers lightningOffers = new MerchantOffers();
    private MerchantOffers holyOffers = new MerchantOffers();
    private MerchantOffers enderOffers = new MerchantOffers();
    private MerchantOffers bloodOffers = new MerchantOffers();
    private MerchantOffers evocationOffers = new MerchantOffers();
    private MerchantOffers natureOffers = new MerchantOffers();
    private MerchantOffers ballOffers = new MerchantOffers();

    public AineEntity(EntityType<? extends PathfinderMob> p_21683_, Level p_21684_) {
        super(p_21683_, p_21684_);
    }

    @Override
    public boolean hurt(@NotNull DamageSource source, float value) {
        if(FMLEnvironment.production) {
            return false;
        }
        if (source.getEntity() instanceof Player player && player.isCreative()) {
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
            initOffers();
            startTrade(serverPlayer);
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide) {
            //位置矫正保险
            if (tickCount % 100 == 0) {
                BlockPos myPos = this.getOnPos();
                if (myPos.getX() != WorldUtils.AINE_POS.getX() || myPos.getZ() != WorldUtils.AINE_POS.getZ()) {
                    this.setPos(new BlockPos(WorldUtils.AINE_POS).getCenter());
                }
            }

        }
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, this::deployAnimController));
    }

    protected <E extends AineEntity> PlayState deployAnimController(final AnimationState<E> state) {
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
        return offers;
    }

    public void initOffers() {
        iceOffers = new MerchantOffers();
        fireOffers = new MerchantOffers();
        lightningOffers = new MerchantOffers();
        holyOffers = new MerchantOffers();
        enderOffers = new MerchantOffers();
        bloodOffers = new MerchantOffers();
        evocationOffers = new MerchantOffers();
        natureOffers = new MerchantOffers();
        ballOffers = new MerchantOffers();
        // 冰霜
        iceOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FROZEN_BONE_SHARD.get(), 1),
                new ItemStack(Items.SNOWBALL, 1),
                getSpellScroll(SpellRegistry.FROSTBITE_SPELL.get()),
                142857, 0, 0.01f));
        iceOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FROZEN_BONE_SHARD.get(), 2),
                new ItemStack(Items.SNOWBALL, 1),
                getSpellScroll(SpellRegistry.FROSTWAVE_SPELL.get()),
                142857, 0, 0.01f));
        iceOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FROZEN_BONE_SHARD.get(), 3),
                new ItemStack(Items.ICE, 1),
                getSpellScroll(SpellRegistry.CONE_OF_COLD_SPELL.get()),
                142857, 0, 0.01f));
        iceOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FROZEN_BONE_SHARD.get(), 1),
                new ItemStack(Items.SNOWBALL, 1),
                getSpellScroll(SpellRegistry.ICE_SPIKES_SPELL.get()),
                142857, 0, 0.01f));
        iceOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FROZEN_BONE_SHARD.get(), 2),
                new ItemStack(Items.ICE, 1),
                getSpellScroll(SpellRegistry.ICE_TOMB_SPELL.get()),
                142857, 0, 0.01f));
        iceOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FROZEN_BONE_SHARD.get(), 1),
                new ItemStack(Items.ARROW, 1),
                getSpellScroll(SpellRegistry.ICICLE_SPELL.get()),
                142857, 0, 0.01f));
        iceOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FROZEN_BONE_SHARD.get(), 3),
                new ItemStack(Items.ICE, 1),
                getSpellScroll(SpellRegistry.RAY_OF_FROST_SPELL.get()),
                142857, 0, 0.01f));
        iceOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FROZEN_BONE_SHARD.get(), 3),
                new ItemStack(Items.SNOWBALL, 1),
                getSpellScroll(SpellRegistry.SNOWBALL_SPELL.get()),
                142857, 0, 0.01f));
        iceOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FROZEN_BONE_SHARD.get(), 1),
                new ItemStack(Items.SNOWBALL, 10),
                getSpellScroll(SpellRegistry.ICE_BLOCK_SPELL.get()),
                142857, 0, 0.01f));

        // 炽焰
        fireOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 1),
                new ItemStack(Items.BLAZE_POWDER, 1),
                getSpellScroll(SpellRegistry.BLAZE_STORM_SPELL.get()),
                142857, 0, 0.01f));
        fireOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 1),
                new ItemStack(Items.SPECTRAL_ARROW, 1),
                getSpellScroll(SpellRegistry.FIRE_ARROW_SPELL.get()),
                142857, 0, 0.01f));
        fireOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 1),
                new ItemStack(Items.SPECTRAL_ARROW, 1),
                getSpellScroll(SpellRegistry.FIREBOLT_SPELL.get()),
                142857, 0, 0.01f));
        fireOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 1),
                new ItemStack(Items.BLAZE_POWDER, 1),
                getSpellScroll(SpellRegistry.FIRE_BREATH_SPELL.get()),
                142857, 0, 0.01f));
        fireOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 3),
                new ItemStack(Items.MAGMA_CREAM, 1),
                getSpellScroll(SpellRegistry.FIREBALL_SPELL.get()),
                142857, 0, 0.01f));
        fireOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 3),
                new ItemStack(Items.MAGMA_CREAM, 1),
                getSpellScroll(SpellRegistry.FLAMING_BARRAGE_SPELL.get()),
                142857, 0, 0.01f));
        fireOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 3),
                new ItemStack(Items.BLAZE_POWDER, 1),
                getSpellScroll(SpellRegistry.FLAMING_STRIKE_SPELL.get()),
                142857, 0, 0.01f));
        fireOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 2),
                new ItemStack(Items.MAGMA_CREAM, 1),
                getSpellScroll(SpellRegistry.MAGMA_BOMB_SPELL.get()),
                142857, 0, 0.01f));
        fireOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 3),
                new ItemStack(Items.BLAZE_POWDER, 1),
                getSpellScroll(SpellRegistry.RAISE_HELL_SPELL.get()),
                142857, 0, 0.01f));
        fireOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 1),
                new ItemStack(Items.BLAZE_POWDER, 1),
                getSpellScroll(SpellRegistry.SCORCH_SPELL.get()),
                142857, 0, 0.01f));

        // 唤魔
        evocationOffers.add(new MerchantOffer(
                new ItemStack(Items.EMERALD, 3),
                new ItemStack(Items.ARROW, 1),
                getSpellScroll(SpellRegistry.ARROW_VOLLEY_SPELL.get()),
                142857, 0, 0.01f));
        evocationOffers.add(new MerchantOffer(
                new ItemStack(Items.EMERALD, 3),
                new ItemStack(Items.CREEPER_HEAD, 1),
                getSpellScroll(SpellRegistry.CHAIN_CREEPER_SPELL.get()),
                142857, 0, 0.01f));
        evocationOffers.add(new MerchantOffer(
                new ItemStack(Items.EMERALD, 1),
                new ItemStack(Items.GHAST_TEAR, 1),
                getSpellScroll(SpellRegistry.FANG_STRIKE_SPELL.get()),
                142857, 0, 0.01f));
        evocationOffers.add(new MerchantOffer(
                new ItemStack(Items.EMERALD, 2),
                new ItemStack(Items.GHAST_TEAR, 1),
                getSpellScroll(SpellRegistry.FANG_WARD_SPELL.get()),
                142857, 0, 0.01f));
        evocationOffers.add(new MerchantOffer(
                new ItemStack(Items.EMERALD, 1),
                new ItemStack(Items.GUNPOWDER, 1),
                getSpellScroll(SpellRegistry.FIRECRACKER_SPELL.get()),
                142857, 0, 0.01f));
        evocationOffers.add(new MerchantOffer(
                new ItemStack(Items.EMERALD, 1),
                new ItemStack(Items.GHAST_TEAR, 1),
                getSpellScroll(SpellRegistry.GUST_SPELL.get()),
                142857, 0, 0.01f));
        evocationOffers.add(new MerchantOffer(
                new ItemStack(Items.EMERALD, 1),
                new ItemStack(Items.CREEPER_HEAD, 1),
                getSpellScroll(SpellRegistry.LOB_CREEPER_SPELL.get()),
                142857, 0, 0.01f));
        evocationOffers.add(new MerchantOffer(
                new ItemStack(Items.EMERALD, 1),
                new ItemStack(Items.GHAST_TEAR, 1),
                getSpellScroll(SpellRegistry.SHIELD_SPELL.get()),
                142857, 0, 0.01f));

        // 雷霆
        lightningOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.LIGHTNING_BOTTLE.get(), 1),
                new ItemStack(AetherBlocks.CRYSTAL_LEAVES.get(), 1),
                getSpellScroll(SpellRegistry.ASCENSION_SPELL.get()),
                142857, 0, 0.01f));
        lightningOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.LIGHTNING_BOTTLE.get(), 1),
                new ItemStack(AetherBlocks.CRYSTAL_LEAVES.get(), 1),
                getSpellScroll(SpellRegistry.BALL_LIGHTNING_SPELL.get()),
                142857, 0, 0.01f));
        lightningOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.LIGHTNING_BOTTLE.get(), 1),
                new ItemStack(AetherBlocks.CRYSTAL_LEAVES.get(), 1),
                getSpellScroll(SpellRegistry.CHAIN_LIGHTNING_SPELL.get()),
                142857, 0, 0.01f));
        lightningOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.LIGHTNING_BOTTLE.get(), 1),
                new ItemStack(AetherBlocks.CRYSTAL_LEAVES.get(), 1),
                getSpellScroll(SpellRegistry.ELECTROCUTE_SPELL.get()),
                142857, 0, 0.01f));
        lightningOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.LIGHTNING_BOTTLE.get(), 1),
                new ItemStack(AetherBlocks.CRYSTAL_LEAVES.get(), 1),
                getSpellScroll(SpellRegistry.LIGHTNING_BOLT_SPELL.get()),
                142857, 0, 0.01f));
        lightningOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.LIGHTNING_BOTTLE.get(), 1),
                new ItemStack(AetherBlocks.CRYSTAL_LEAVES.get(), 1),
                getSpellScroll(SpellRegistry.LIGHTNING_LANCE_SPELL.get()),
                142857, 0, 0.01f));
        lightningOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.LIGHTNING_BOTTLE.get(), 2),
                new ItemStack(AetherBlocks.CRYSTAL_LEAVES.get(), 1),
                getSpellScroll(SpellRegistry.SHOCKWAVE_SPELL.get()),
                142857, 0, 0.01f));
        lightningOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.LIGHTNING_BOTTLE.get(), 2),
                new ItemStack(AetherBlocks.CRYSTAL_LEAVES.get(), 1),
                getSpellScroll(SpellRegistry.THUNDERSTORM_SPELL.get()),
                142857, 0, 0.01f));

        // 末影
        enderOffers.add(new MerchantOffer(
                new ItemStack(Items.ENDER_EYE, 1),
                new ItemStack(Items.DRAGON_BREATH, 1),
                getSpellScroll(SpellRegistry.DRAGON_BREATH_SPELL.get()),
                142857, 0, 0.01f));
        enderOffers.add(new MerchantOffer(
                new ItemStack(Items.ENDER_EYE, 1),
                new ItemStack(Items.ARROW, 1),
                getSpellScroll(SpellRegistry.MAGIC_ARROW_SPELL.get()),
                142857, 0, 0.01f));
        enderOffers.add(new MerchantOffer(
                new ItemStack(Items.ENDER_EYE, 1),
                new ItemStack(ItemRegistry.ARCANE_ESSENCE.get(), 1),
                getSpellScroll(SpellRegistry.MAGIC_MISSILE_SPELL.get()),
                142857, 0, 0.01f));
        enderOffers.add(new MerchantOffer(
                new ItemStack(Items.ENDER_EYE, 3),
                new ItemStack(ItemRegistry.ARCANE_ESSENCE.get(), 1),
                getSpellScroll(SpellRegistry.SHADOW_SLASH.get()),
                142857, 0, 0.01f));
        enderOffers.add(new MerchantOffer(
                new ItemStack(Items.ENDER_EYE, 1),
                new ItemStack(ItemRegistry.ARCANE_ESSENCE.get(), 1),
                getSpellScroll(SpellRegistry.STARFALL_SPELL.get()),
                142857, 0, 0.01f));

        // 神圣
        holyOffers.add(new MerchantOffer(
                new ItemStack(Items.GOLDEN_APPLE, 1),
                new ItemStack(ItemRegistry.DIVINE_PEARL.get(), 1),
                getSpellScroll(SpellRegistry.BLESSING_OF_LIFE_SPELL.get()),
                142857, 0, 0.01f));
        holyOffers.add(new MerchantOffer(
                new ItemStack(Items.GOLDEN_APPLE, 5),
                new ItemStack(ItemRegistry.DIVINE_PEARL.get(), 1),
                getSpellScroll(SpellRegistry.DIVINE_SMITE_SPELL.get()),
                142857, 0, 0.01f));
        holyOffers.add(new MerchantOffer(
                new ItemStack(Items.GOLDEN_APPLE, 1),
                new ItemStack(ItemRegistry.DIVINE_PEARL.get(), 1),
                getSpellScroll(SpellRegistry.FORTIFY_SPELL.get()),
                142857, 0, 0.01f));
        holyOffers.add(new MerchantOffer(
                new ItemStack(Items.GOLDEN_APPLE, 5),
                new ItemStack(ItemRegistry.DIVINE_PEARL.get(), 1),
                getSpellScroll(SpellRegistry.GREATER_HEAL_SPELL.get()),
                142857, 0, 0.01f));
        holyOffers.add(new MerchantOffer(
                new ItemStack(Items.GOLDEN_APPLE, 1),
                new ItemStack(ItemRegistry.DIVINE_PEARL.get(), 1),
                getSpellScroll(SpellRegistry.GUIDING_BOLT_SPELL.get()),
                142857, 0, 0.01f));
        holyOffers.add(new MerchantOffer(
                new ItemStack(Items.GOLDEN_APPLE, 4),
                new ItemStack(ItemRegistry.DIVINE_PEARL.get(), 1),
                getSpellScroll(SpellRegistry.HASTE_SPELL.get()),
                142857, 0, 0.01f));
        holyOffers.add(new MerchantOffer(
                new ItemStack(Items.GOLDEN_APPLE, 2),
                new ItemStack(ItemRegistry.DIVINE_PEARL.get(), 1),
                getSpellScroll(SpellRegistry.HEAL_SPELL.get()),
                142857, 0, 0.01f));
        holyOffers.add(new MerchantOffer(
                new ItemStack(Items.GOLDEN_APPLE, 1),
                new ItemStack(ItemRegistry.DIVINE_PEARL.get(), 1),
                getSpellScroll(SpellRegistry.SUNBEAM_SPELL.get()),
                142857, 0, 0.01f));
        holyOffers.add(new MerchantOffer(
                new ItemStack(Items.GOLDEN_APPLE, 1),
                new ItemStack(ItemRegistry.DIVINE_PEARL.get(), 1),
                getSpellScroll(SpellRegistry.WISP_SPELL.get()),
                142857, 0, 0.01f));

        // 猩红
        bloodOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.BLOOD_VIAL.get(), 1),
                new ItemStack(ItemRegistry.BLOODY_VELLUM.get(), 1),
                getSpellScroll(SpellRegistry.BLOOD_NEEDLES_SPELL.get()),
                142857, 0, 0.01f));
        bloodOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.BLOOD_VIAL.get(), 1),
                new ItemStack(ItemRegistry.BLOODY_VELLUM.get(), 1),
                getSpellScroll(SpellRegistry.ACUPUNCTURE_SPELL.get()),
                142857, 0, 0.01f));
        bloodOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.BLOOD_VIAL.get(), 3),
                new ItemStack(ItemRegistry.BLOODY_VELLUM.get(), 1),
                getSpellScroll(SpellRegistry.BLOOD_SLASH_SPELL.get()),
                142857, 0, 0.01f));
        bloodOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.BLOOD_VIAL.get(), 1),
                new ItemStack(ItemRegistry.BLOODY_VELLUM.get(), 1),
                getSpellScroll(SpellRegistry.DEVOUR_SPELL.get()),
                142857, 0, 0.01f));
        bloodOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.BLOOD_VIAL.get(), 1),
                new ItemStack(ItemRegistry.BLOODY_VELLUM.get(), 1),
                getSpellScroll(SpellRegistry.RAY_OF_SIPHONING_SPELL.get()),
                142857, 0, 0.01f));
        bloodOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.BLOOD_VIAL.get(), 1),
                new ItemStack(Items.WITHER_SKELETON_SKULL, 1),
                getSpellScroll(SpellRegistry.WITHER_SKULL_SPELL.get()),
                142857, 0, 0.01f));

        // 自然
        natureOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FIREFLY_JAR_ITEM.get(), 1),
                new ItemStack(Items.MOSS_BLOCK, 1),
                getSpellScroll(SpellRegistry.EARTHQUAKE_SPELL.get()),
                142857, 0, 0.01f));
        natureOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FIREFLY_JAR_ITEM.get(), 1),
                new ItemStack(Items.SHROOMLIGHT, 1),
                getSpellScroll(SpellRegistry.FIREFLY_SWARM_SPELL.get()),
                142857, 0, 0.01f));
        natureOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FIREFLY_JAR_ITEM.get(), 1),
                new ItemStack(Items.ARROW, 1),
                getSpellScroll(SpellRegistry.POISON_ARROW_SPELL.get()),
                142857, 0, 0.01f));
        natureOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FIREFLY_JAR_ITEM.get(), 1),
                new ItemStack(Items.MUD, 1),
                getSpellScroll(SpellRegistry.POISON_BREATH_SPELL.get()),
                142857, 0, 0.01f));
        natureOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FIREFLY_JAR_ITEM.get(), 1),
                new ItemStack(Items.MUD, 1),
                getSpellScroll(SpellRegistry.POISON_SPLASH_SPELL.get()),
                142857, 0, 0.01f));
        natureOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FIREFLY_JAR_ITEM.get(), 2),
                new ItemStack(Items.SPIDER_EYE, 1),
                getSpellScroll(SpellRegistry.SPIDER_ASPECT_SPELL.get()),
                142857, 0, 0.01f));
        natureOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FIREFLY_JAR_ITEM.get(), 3),
                new ItemStack(Items.MOSS_BLOCK, 1),
                getSpellScroll(SpellRegistry.STOMP_SPELL.get()),
                142857, 0, 0.01f));

        ballOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FROZEN_BONE_SHARD.get(), 4),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.ICE_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        ballOffers.add(new MerchantOffer(
                new ItemStack(Items.BLAZE_ROD, 4),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.FIRE_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        ballOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.BLOODY_VELLUM.get(), 4),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.BLOOD_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        ballOffers.add(new MerchantOffer(
                new ItemStack(Items.ENDER_EYE, 4),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.ENDER_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        ballOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.FIREFLY_JAR_ITEM.get(), 4),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.NATURE_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        ballOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.LIGHTNING_BOTTLE.get(), 1),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.LIGHTNING_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        ballOffers.add(new MerchantOffer(
                new ItemStack(Items.EMERALD, 4),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.EVOCATION_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        ballOffers.add(new MerchantOffer(
                new ItemStack(Items.NETHERITE_INGOT, 4),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.PROTECTION_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        ballOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.DIVINE_PEARL.get(), 4),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.HOLY_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        ballOffers.add(new MerchantOffer(
                new ItemStack(ItemRegistry.ARCANE_ESSENCE.get(), 4),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.MANA_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        ballOffers.add(new MerchantOffer(
                new ItemStack(CRItems.SOUL_FRAGMENT.get(), 1),
                new ItemStack(CRItems.ARTIFACT_TICKET.get(), 1),
                ItemRegistry.COOLDOWN_UPGRADE_ORB.get().getDefaultInstance(),
                142857, 0, 0.01f));
        offers = new MerchantOffers();
        for (MerchantOffers category : java.util.List.of(iceOffers, fireOffers, lightningOffers, holyOffers, enderOffers, bloodOffers, evocationOffers, natureOffers, ballOffers)) {
            offers.addAll(category);
        }
    }

    public ItemStack getSpellScroll(AbstractSpell spell) {
        var itemstack = new ItemStack(ItemRegistry.SCROLL.get());
        ISpellContainer.createScrollContainer(spell, Math.max(spell.getMaxLevel() / 2, 1), itemstack);
        return itemstack;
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
