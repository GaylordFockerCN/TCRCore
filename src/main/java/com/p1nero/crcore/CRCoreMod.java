package com.p1nero.crcore;

import artifacts.registry.ModItems;
import com.aetherteam.aether.entity.AetherEntityTypes;
import com.bobmowzie.mowziesmobs.server.entity.EntityHandler;
import com.brass_amber.ba_bt.init.BTEntityType;
import com.github.L_Ender.cataclysm.init.ModEntities;
import com.mojang.logging.LogUtils;
import com.p1nero.crcore.block.CRBlocks;
import com.p1nero.crcore.block.entity.CRBlockEntities;
import com.p1nero.crcore.combat.CRSkillSlots;
import com.p1nero.crcore.effect.CREffects;
import com.p1nero.crcore.entity.CREntities;
import com.p1nero.crcore.event.gameplay.LivingEntityEventListeners;
import com.p1nero.crcore.event.gameplay.PlayerEventListeners;
import com.p1nero.crcore.gamerule.CRGameRules;
import com.p1nero.crcore.item.CRItemTabs;
import com.p1nero.crcore.item.CRItems;
import com.p1nero.crcore.network.CRPacketHandler;
import com.p1nero.crcore.sound.CRSounds;
import com.p1nero.crcore.util.ItemUtils;
import com.p1nero.crcore.util.WorldUtils;
import com.p1nero.crcore.worldgen.CRStructures;
import com.p1nero.p1nero_ec.PEpicCataclysmMod;
import com.p1nero.tcr_bosses.entity.TCRBossEntities;
import com.wintercogs.beyonddimensions.common.init.BDItems;
import dev.ftb.mods.ftbteams.api.event.TeamEvent;
import java.util.List;
import java.util.Locale;
import net.genzyuro.uniqueaccessories.registry.UAItems;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.world.item.Item;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.ForgeRegistries;
import org.slf4j.Logger;
import yesman.epicfight.skill.SkillSlot;

@Mod(CRCoreMod.MOD_ID)
public class CRCoreMod {
    public static final String MOD_ID = "cr_core";
    public static final Logger LOGGER = LogUtils.getLogger();
    private static boolean coolMod = false;
    private static boolean worldEditLoaded;
    private static boolean xaeroMapLoaded;
    private static boolean journeyMapLoaded;
    private static boolean epicParCoolLoaded;

    public CRCoreMod(FMLJavaModLoadingContext context) {
        SkillSlot.ENUM_MANAGER.registerEnumCls(CRCoreMod.MOD_ID, CRSkillSlots.class);
        IEventBus bus = context.getModEventBus();
        bus.addListener(this::commonSetup);
        bus.addListener(this::addPackFindersEvent);
        CRSounds.REGISTRY.register(bus);
        CREntities.REGISTRY.register(bus);
        CRBlocks.REGISTRY.register(bus);
        CRBlockEntities.REGISTRY.register(bus);
        CRItems.REGISTRY.register(bus);
        CRItemTabs.TABS.register(bus);
        CREffects.REGISTRY.register(bus);
        CRStructures.STRUCTURE_TYPES.register(bus);
        CRStructures.STRUCTURE_PIECE.register(bus);
        CRGameRules.register();
        if(FMLEnvironment.dist.isDedicatedServer() && ModList.get().isLoaded("aaa_particles")) {
            throw new IllegalStateException("[The Casket of Reveries]: AAA Particles mod is detected on server side. Please remove it or use our official server pack on curseforge additional file otherwise it will crash.");
        }
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            worldEditLoaded = ModList.get().isLoaded("worldedit");
            xaeroMapLoaded = ModList.get().isLoaded("xaerominimap");
            journeyMapLoaded = ModList.get().isLoaded("journeymap");
            epicParCoolLoaded = ModList.get().isLoaded("epicparcool");
            CRPacketHandler.register();

            List<String> coolModList = List.of("apotheosis");
            coolModList.forEach(s -> {
                if (ModList.get().isLoaded(s)) {
                    coolMod = true;
                }
            });
            PlayerEventListeners.illegalItems.add(UAItems.STARVED_WOLF_SKULL.get());
            PlayerEventListeners.illegalItems.add(artifacts.registry.ModItems.VAMPIRIC_GLOVE.get());
            PlayerEventListeners.illegalItems.add(UAItems.BURNING_SOUL.get());
            PlayerEventListeners.illegalItems.add(artifacts.registry.ModItems.SCARF_OF_INVISIBILITY.get());
            PlayerEventListeners.illegalItems.add(ModItems.CROSS_NECKLACE.get());//可能导致招架bug
            PlayerEventListeners.illegalItems.add(BDItems.NET_FEEDER_ITEM.get());
            if (ModList.get().isLoaded("create")) {
                Item item = ForgeRegistries.ITEMS.getValue(ResourceLocation.parse("create:crafting_blueprint"));
                if (item != null) {
                    PlayerEventListeners.illegalItems.add(item);
                }
            }

            LivingEntityEventListeners.illegalEntityTypes.addAll(List.of(
                    BTEntityType.BT_CULTIST.get(),
                    AetherEntityTypes.FIRE_MINION.get(),
                    EntityHandler.NAGA.get(),
                    ModEntities.URCHINKIN.get(),
                    ModEntities.KOBOLETON.get(),
                    ModEntities.ELITE_DRAUGR.get(),
                    ModEntities.ROYAL_DRAUGR.get(),
                    ModEntities.DRAUGR.get(),
                    ModEntities.LIONFISH.get(),
                    ModEntities.DEEPLING_BRUTE.get(),
                    ModEntities.DEEPLING.get()
            ));

            ItemUtils.initAdditionalInfoItems();

            PEpicCataclysmMod.astrapeLock = CRCoreMod.getInfo("pec_weapon_lock", WorldUtils.SAMSARA_NAME,
                    TCRBossEntities.SCYLLA_HUMANOID.get().getDescription().copy().withStyle(ChatFormatting.AQUA)).withStyle(ChatFormatting.RED);
            PEpicCataclysmMod.ceraunusLock = CRCoreMod.getInfo("pec_weapon_lock", WorldUtils.SAMSARA_NAME,
                    TCRBossEntities.SCYLLA_HUMANOID.get().getDescription().copy().withStyle(ChatFormatting.AQUA)).withStyle(ChatFormatting.RED);

            PEpicCataclysmMod.dualAnnihilatorLock = CRCoreMod.getInfo("pec_weapon_lock", WorldUtils.SAMSARA_NAME,
                    TCRBossEntities.MALEDICTUS_HUMANOID.get().getDescription().copy().withStyle(ChatFormatting.DARK_GREEN)).withStyle(ChatFormatting.RED);
            PEpicCataclysmMod.soulRenderLock = CRCoreMod.getInfo("pec_weapon_lock", WorldUtils.SAMSARA_NAME,
                    TCRBossEntities.MALEDICTUS_HUMANOID.get().getDescription().copy().withStyle(ChatFormatting.DARK_GREEN)).withStyle(ChatFormatting.RED);

            PEpicCataclysmMod.gauntletOfGuardLock = CRCoreMod.getInfo("pec_weapon_lock", WorldUtils.SAMSARA_NAME,
                    TCRBossEntities.ENDER_GUARDIAN_HUMANOID.get().getDescription().copy().withStyle(ChatFormatting.DARK_PURPLE)).withStyle(ChatFormatting.RED);

            PEpicCataclysmMod.infernalForgeLock = CRCoreMod.getInfo("pec_weapon_lock", WorldUtils.SAMSARA_NAME,
                    TCRBossEntities.NETHERITE_HUMANOID.get().getDescription().copy().withStyle(ChatFormatting.DARK_RED)).withStyle(ChatFormatting.RED);

            PEpicCataclysmMod.tidalClawLock = CRCoreMod.getInfo("pec_weapon_lock", WorldUtils.SAMSARA_NAME,
                    TCRBossEntities.LEVIATHAN_HUMANOID.get().getDescription().copy().withStyle(ChatFormatting.LIGHT_PURPLE)).withStyle(ChatFormatting.RED);

            PEpicCataclysmMod.wrathOfTheDesertLock = CRCoreMod.getInfo("pec_weapon_lock", WorldUtils.SAMSARA_NAME,
                    TCRBossEntities.ANCIENT_REMNANT_HUMANOID.get().getDescription().copy().withStyle(ChatFormatting.YELLOW)).withStyle(ChatFormatting.RED);

            PEpicCataclysmMod.theIncineratorLock = CRCoreMod.getInfo("pec_weapon_lock", WorldUtils.SAMSARA_NAME,
                    TCRBossEntities.IGNIS_HUMANOID.get().getDescription().copy().withStyle(ChatFormatting.RED)).withStyle(ChatFormatting.RED);

            TeamEvent.PLAYER_JOINED_PARTY.register(PlayerEventListeners::onPlayerTeamChanged);
            TeamEvent.CREATED.register(PlayerEventListeners::onTeamCreated);
        });
    }

    public static boolean hasCoolMod() {
        return coolMod;
    }

    private void addPackFindersEvent(AddPackFindersEvent event) {
        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            String name = "i18n";
            var resourcePath = ModList.get().getModFileById(MOD_ID).getFile().findResource("packs/" + name);
            var pack = Pack.readMetaAndCreate(name, CRCoreMod.getInfo("i18n_pack"), true,
                    (path) -> new PathPackResources(path, resourcePath, false), PackType.CLIENT_RESOURCES, Pack.Position.TOP, PackSource.BUILT_IN);
            event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
        }

        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            String name = "zh_cn_patch";
            var resourcePath = ModList.get().getModFileById(MOD_ID).getFile().findResource("packs/" + name);
            var pack = Pack.readMetaAndCreate(name, Component.literal("Chinese Patch"), true,
                    (path) -> new PathPackResources(path, resourcePath, false), PackType.CLIENT_RESOURCES, Pack.Position.TOP, PackSource.BUILT_IN);
            event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
        }

        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            String name = "cr_assets";
            var resourcePath = ModList.get().getModFileById(MOD_ID).getFile().findResource("packs/" + name);
            var pack = Pack.readMetaAndCreate(name, Component.literal("The Casket of Reveries Assets - Override"), true,
                    (path) -> new PathPackResources(path, resourcePath, false), PackType.CLIENT_RESOURCES, Pack.Position.TOP, PackSource.BUILT_IN);
            event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
        }

        if (event.getPackType() == PackType.CLIENT_RESOURCES) {
            String name = "custom_models";
            var resourcePath = ModList.get().getModFileById(MOD_ID).getFile().findResource("packs/" + name);
            var pack = Pack.readMetaAndCreate(name, CRCoreMod.getInfo("more_beautiful_models_and_trail"), false,
                    (path) -> new PathPackResources(path, resourcePath, false), PackType.CLIENT_RESOURCES, Pack.Position.TOP, PackSource.BUILT_IN);
            event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
        }

        //idas为可选
        if (event.getPackType() == PackType.SERVER_DATA && ModList.get().isLoaded("idas")) {
            String name = "idas_modify";
            var resourcePath = ModList.get().getModFileById(MOD_ID).getFile().findResource("packs/" + name);
            var pack = Pack.readMetaAndCreate(name, Component.literal("The Casket of Reveries Data - IDAS Override"), true,
                    (path) -> new PathPackResources(path, resourcePath, false), PackType.SERVER_DATA, Pack.Position.TOP, PackSource.WORLD);
            event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
        }

        if (event.getPackType() == PackType.SERVER_DATA) {
            String name = "cr_data";
            var resourcePath = ModList.get().getModFileById(MOD_ID).getFile().findResource("packs/" + name);
            var pack = Pack.readMetaAndCreate(name, Component.literal("The Casket of Reveries Data - Override"), true,
                    (path) -> new PathPackResources(path, resourcePath, false), PackType.SERVER_DATA, Pack.Position.TOP, PackSource.WORLD);
            event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
        }

        if (event.getPackType() == PackType.SERVER_DATA) {
            String name = "structure_set_control";
            var resourcePath = ModList.get().getModFileById(MOD_ID).getFile().findResource("packs/" + name);
            var pack = Pack.readMetaAndCreate(name, Component.literal("The Casket of Reveries Structure Sets - Override"), true,
                    (path) -> new PathPackResources(path, resourcePath, false), PackType.SERVER_DATA, Pack.Position.TOP, PackSource.WORLD);
            event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));

        }
    }

    public static boolean isWorldEditLoad() {
        return worldEditLoaded;
    }

    /**
     * 做成联动，低配机需移除
     */
    public static boolean isXaeroMapLoaded() {
        return xaeroMapLoaded;
    }

    public static boolean isJourneyMapLoaded() {
        return journeyMapLoaded;
    }

    public static boolean isEpicParCoolLoaded() {
        return epicParCoolLoaded;
    }

    public static MutableComponent getInfo(String key) {
        return Component.translatable("info.cr_core." + key);
    }

    public static String getInfoKey(String key) {
        return "info.cr_core." + key;
    }

    public static MutableComponent getInfo(String key, Object... objects) {
        return Component.translatable("info.cr_core." + key, objects);
    }

    public static ResourceLocation prefix(String name) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, name.toLowerCase(Locale.ROOT));
    }

}
