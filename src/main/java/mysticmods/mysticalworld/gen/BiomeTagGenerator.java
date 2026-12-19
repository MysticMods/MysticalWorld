package mysticmods.mysticalworld.gen;

import mysticmods.mysticalworld.MWTags;
import mysticmods.mysticalworld.MysticalWorld;
import net.minecraft.core.Registry;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeRegistryTagsProvider;
import net.minecraftforge.registries.ForgeRegistries;

public class BiomeTagGenerator extends ForgeRegistryTagsProvider<Biome> {
  public BiomeTagGenerator(DataGenerator generatorIn, ExistingFileHelper helper) {
    super(generatorIn, ForgeRegistries.BIOMES, MysticalWorld.MODID, helper);
  }

  private static TagKey<Biome> vanilla(String path) {
    return TagKey.create(Registry.BIOME_REGISTRY, ResourceLocation.withDefaultNamespace(path));
  }

  private static ResourceLocation forge(String path) {
    return ResourceLocation.fromNamespaceAndPath("forge", path);
  }

  private static ResourceLocation common(String path) {
    return ResourceLocation.fromNamespaceAndPath("c", path);
  }

  @Override
  protected void addTags() {
    tag(MWTags.Biomes.HAS_DEER_SPAWNS).addTag(vanilla("is_forest"))
        .addTag(vanilla("is_taiga"))
        .addTag(vanilla("has_structure/village_plains"))
        .addOptionalTag(forge("is_cold/overworld"))
        .addOptionalTag(forge("is_forest"))
        .addOptionalTag(forge("is_plains"))
        .addOptionalTag(forge("is_coniferous"))
        .addOptionalTag(common("forest"))
        .addOptionalTag(common("taiga"))
        .addOptionalTag(common("climate_cold"))
        .addOptionalTag(common("plains"));
    tag(MWTags.Biomes.HAS_SPROUT_SPAWNS).addTag(vanilla("is_forest"))
        .addTag(vanilla("is_river"))
        .addTag(vanilla("is_beach"))
        .addTag(vanilla("has_structure/ruined_portal_swamp"))
        .addTag(vanilla("has_structure/jungle_temple"))
        .addTag(vanilla("is_jungle"))
        .addOptionalTag(forge("is_dense/overworld"))
        .addOptionalTag(forge("is_wet/overworld"))
        .addOptionalTag(common("forest"))
        .addOptionalTag(common("river"))
        .addOptionalTag(common("beach"));
    tag(MWTags.Biomes.HAS_HELL_SPROUT_SPAWNS).addTag(vanilla("is_nether"))
        .addOptionalTag(forge("is_nether"))
        .addOptionalTag(common("in_nether"));
    tag(MWTags.Biomes.HAS_FENNEC_SPAWNS).addTag(vanilla("is_badlands"))
        .addTag(vanilla("has_structure/desert_pyramid"))
        .addTag(vanilla("is_savanna"))
        .addOptionalTag(forge("is_desert"))
        .addOptionalTag(forge("is_sandy"))
        .addOptionalTag(forge("is_dry/overworld"))
        .addOptionalTag(common("mesa"))
        .addOptionalTag(common("desert"))
        .addOptionalTag(common("savanna"));
    tag(MWTags.Biomes.HAS_BEETLE_SPAWNS).addTag(vanilla("is_jungle"))
        .addTag(vanilla("has_structure/jungle_temple"))
        .addTag(vanilla("is_forest"))
        .addTag(vanilla("has_structure/village_plains"))
        .addTag(vanilla("has_structure/ruined_portal_swamp"))
        .addOptionalTag(forge("is_swamp"))
        .addOptionalTag(forge("is_dense/overworld"))
        .addOptionalTag(forge("is_plains"))
        .addOptionalTag(common("forest"))
        .addOptionalTag(common("jungle"))
        .addOptionalTag(common("swamp"))
        .addOptionalTag(common("plains"));
    tag(MWTags.Biomes.HAS_FROG_SPAWNS).addTag(vanilla("is_jungle"))
        .addTag(vanilla("is_beach"))
        .addTag(vanilla("is_river"))
        .addTag(vanilla("has_structure/ruined_portal_swamp"))
        .addOptionalTag(forge("is_swamp"))
        .addOptionalTag(common("swamp"))
        .addOptionalTag(common("jungle"))
        .addOptionalTag(common("beach"))
        .addOptionalTag(common("river"));
    tag(MWTags.Biomes.HAS_ENDERMINI_SPAWNS).addTag(vanilla("is_end"))
        .addOptionalTag(forge("is_end"))
        .addOptionalTag(common("in_the_end"));
    tag(MWTags.Biomes.HAS_LAVA_CAT_SPAWNS).addTag(vanilla("is_nether"))
        .addOptionalTag(forge("is_nether"))
        .addOptionalTag(common("in_nether"));
    tag(MWTags.Biomes.HAS_OWL_SPAWNS).addTag(vanilla("is_forest"))
        .addTag(vanilla("is_mountain"))
        .addTag(vanilla("is_taiga"))
        .addTag(vanilla("has_structure/village_snowy"))
        .addOptionalTag(forge("is_cold/overworld"))
        .addOptionalTag(forge("is_forest"))
        .addOptionalTag(forge("is_plains"))
        .addOptionalTag(forge("is_coniferous"))
        .addOptionalTag(common("forest"))
        .addOptionalTag(common("taiga"))
        .addOptionalTag(common("climate_cold"))
        .addOptionalTag(common("mountain"));
    tag(MWTags.Biomes.HAS_DUCK_SPAWNS).addTag(vanilla("is_river"))
        .addTag(vanilla("is_beach"))
        .addTag(vanilla("has_structure/ruined_portal_swamp"))
        .addOptionalTag(forge("is_wet/overworld"))
        .addOptionalTag(forge("is_swamp"))
        .addOptionalTag(common("river"))
        .addOptionalTag(common("swamp"))
        .addOptionalTag(common("beach"));
    tag(MWTags.Biomes.HAS_CLAM_SPAWNS).addTag(vanilla("is_ocean"))
        .addTag(vanilla("is_river"))
        .addTag(vanilla("is_beach"))
        .addTag(vanilla("has_structure/ruined_portal_swamp"))
        .addOptionalTag(forge("is_swamp"))
        .addOptionalTag(forge("is_wet/overworld"))
        .addOptionalTag(common("ocean"))
        .addOptionalTag(common("river"))
        .addOptionalTag(common("beach"))
        .addOptionalTag(common("swamp"));
    tag(MWTags.Biomes.HAS_ORES).addTag(vanilla("is_overworld"))
        .addTag(vanilla("is_nether"))
        .addTag(vanilla("is_end"));
    tag(MWTags.Biomes.HAS_CHARRED_TREES).addTag(vanilla("is_savanna"))
        .addTag(vanilla("is_forest"))
        .addOptionalTag(forge("is_dead"))
        .addOptionalTag(forge("is_sandy"))
        .addOptionalTag(forge("is_wasteland"))
        .addOptionalTag(common("savanna"))
        .addOptionalTag(common("forest"))
        .addOptionalTag(common("desert"));
    tag(MWTags.Biomes.HAS_STONEPETAL).addTag(vanilla("is_mountain"))
        .addTag(vanilla("is_hill"))
        .addOptionalTag(forge("is_mountain"))
        .addOptionalTag(forge("is_peak"))
        .addOptionalTag(forge("is_slope"))
        .addOptionalTag(common("mountain"));
    tag(MWTags.Biomes.HAS_WILD_AUBERGINE).addTag(vanilla("is_forest"))
        .addTag(vanilla("is_jungle"))
        .addTag(vanilla("is_hill"))
        .addTag(vanilla("has_structure/village_plains"))
        .addOptionalTag(forge("is_lush"))
        .addOptionalTag(forge("is_plains"))
        .addOptionalTag(common("forest"))
        .addOptionalTag(common("jungle"))
        .addOptionalTag(common("plains"));
    tag(MWTags.Biomes.HAS_HUT).addTag(vanilla("is_savanna"))
        .addTag(vanilla("has_structure/village_plains"))
        .addOptionalTag(forge("is_plains"))
        .addOptionalTag(common("plains"));
    tag(MWTags.Biomes.HAS_RUINED_HUT).addTag(vanilla("is_savanna"))
        .addTag(vanilla("has_structure/village_plains"))
        .addOptionalTag(forge("is_plains"))
        .addOptionalTag(common("plains"));
    tag(MWTags.Biomes.HAS_BARROW).addTag(vanilla("is_savanna"))
        .addTag(vanilla("has_structure/village_plains"))
        .addOptionalTag(forge("is_plains"))
        .addOptionalTag(common("plains"));
    tag(MWTags.Biomes.HAS_DESERT_HUT).addTag(vanilla("has_structure/desert_pyramid"))
        .addOptionalTag(forge("is_desert"))
        .addOptionalTag(common("desert"));
  }

  @Override
  public String getName() {
    return "Biome Tag Provider";
  }
}
