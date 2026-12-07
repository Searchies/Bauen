package net.searchies.bauen.init.datagen;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Util;
//? if <26.3 {
import net.minecraft.world.item.equipment.trim.MaterialAssetGroup;
//?}
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.searchies.bauen.Bauen;

public class ModTrimMaterials {
    public static final ResourceKey<TrimMaterial> PRISMARINE = registryKey("prismarine");

    public static void bootstrap(BootstrapContext<TrimMaterial> bootstrapContext) {
        register(bootstrapContext, PRISMARINE, Style.EMPTY.withColor(6865827),
                //? if <26.3 {
                MaterialAssetGroup.create("prismarine")
                //?} else {
                /*ModTrimMaterials.Palette.PRISMARINE
                *///?}
        );
    }

    private static void register(BootstrapContext<TrimMaterial> bootstrapContext, ResourceKey<TrimMaterial> resourceKey, Style style,
                 //? if <26.3 {
                 MaterialAssetGroup materialAssetGroup
                 //?} else {
                 /*ModTrimMaterials.Palette palette
                 *///?}
    ) {
        Component component = Component.translatable(Util.makeDescriptionId("trim_material", resourceKey.identifier())).withStyle(style);
        bootstrapContext.register(resourceKey, new TrimMaterial(
                //? if <26.3 {
                materialAssetGroup
                //?} else {
                /*palette.id()
                *///?}
                , component));
    }

    private static ResourceKey<TrimMaterial> registryKey(String string) {
        return ResourceKey.create(Registries.TRIM_MATERIAL, Bauen.id(string));
    }

    //? if >= 26.3 {
    /*public enum Palette {
        PRISMARINE("prismarine");

        private final String suffix;
        private final Identifier id;

        Palette(final String name) {
            this.suffix = name;
            this.id = Bauen.id("trim/" + name);
        }

        public String suffix() {
            return this.suffix;
        }

        public Identifier id() {
            return this.id;
        }
    }
    *///?}
}