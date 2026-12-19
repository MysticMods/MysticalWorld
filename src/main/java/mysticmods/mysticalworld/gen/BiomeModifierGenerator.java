package mysticmods.mysticalworld.gen;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import com.tterrag.registrate.util.entry.RegistryEntry;
import mysticmods.mysticalworld.MWTags;
import mysticmods.mysticalworld.MysticalWorld;
import mysticmods.mysticalworld.init.ModEntities;
import mysticmods.mysticalworld.init.ModFeatures;
import net.minecraft.core.HolderSet;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.RegistryOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraftforge.common.crafting.conditions.ICondition;
import net.minecraftforge.common.crafting.conditions.ModLoadedCondition;
import net.minecraftforge.common.crafting.conditions.NotCondition;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.JsonCodecProvider;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BiomeModifierGenerator {
  private final RegistryAccess registryAccess = RegistryAccess.builtinCopy();
  private final RegistryOps<JsonElement> ops = RegistryOps.create(JsonOps.INSTANCE, registryAccess);
  private final Map<ResourceLocation, BiomeModifier> modifiers = new LinkedHashMap<>();
  private final Map<ResourceLocation, ICondition[]> conditions = new HashMap<>();

  public static JsonCodecProvider<BiomeModifier> create(DataGenerator generator, ExistingFileHelper helper) {
    BiomeModifierGenerator gen = new BiomeModifierGenerator();
    gen.addModifiers();
    return JsonCodecProvider.forDatapackRegistry(generator, helper, MysticalWorld.MODID, gen.ops, ForgeRegistries.Keys.BIOME_MODIFIERS, gen.modifiers).setConditions(gen.conditions);
  }

  private void addModifiers() {
    spawns("deer_spawns", MWTags.Biomes.HAS_DEER_SPAWNS, spawner(ModEntities.DEER, 6, 2, 4));
    spawns("sprout_spawns", MWTags.Biomes.HAS_SPROUT_SPAWNS, spawner(ModEntities.GREEN_SPROUT, 2, 1, 2), spawner(ModEntities.PURPLE_SPROUT, 2, 1, 2), spawner(ModEntities.RED_SPROUT, 2, 1, 2), spawner(ModEntities.TAN_SPROUT, 2, 1, 2));
    spawns("hell_sprout_spawns", MWTags.Biomes.HAS_HELL_SPROUT_SPAWNS, spawner(ModEntities.HELL_SPROUT, 2, 1, 2));
    spawns("fennec_spawns", MWTags.Biomes.HAS_FENNEC_SPAWNS, spawner(ModEntities.FENNEC, 4, 1, 3));
    spawns("beetle_spawns", MWTags.Biomes.HAS_BEETLE_SPAWNS, spawner(ModEntities.BEETLE, 5, 2, 4));
    spawns("frog_spawns", MWTags.Biomes.HAS_FROG_SPAWNS, spawner(ModEntities.FROG, 6, 2, 4));
    spawns("endermini_spawns", MWTags.Biomes.HAS_ENDERMINI_SPAWNS, spawner(ModEntities.ENDERMINI, 2, 1, 2));
    spawns("owl_spawns", MWTags.Biomes.HAS_OWL_SPAWNS, spawner(ModEntities.OWL, 9, 1, 3));
    spawns("lava_cat_spawns", MWTags.Biomes.HAS_LAVA_CAT_SPAWNS, spawner(ModEntities.LAVA_CAT, 2, 1, 1));
    spawns("duck_spawns", MWTags.Biomes.HAS_DUCK_SPAWNS, spawner(ModEntities.DUCK, 5, 1, 4));
    spawns("clam_spawns", MWTags.Biomes.HAS_CLAM_SPAWNS, spawner(ModEntities.CLAM, 2, 1, 1));

    features("ores", MWTags.Biomes.HAS_ORES, GenerationStep.Decoration.UNDERGROUND_ORES, ModFeatures.TIN_ORE, ModFeatures.SILVER_ORE, ModFeatures.LEAD_ORE, ModFeatures.SAPPHIRE_ORE, ModFeatures.GRANITE_QUARTZ_ORE);
    features("charred_trees", MWTags.Biomes.HAS_CHARRED_TREES, GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.CHARRED_TREE);
    conditions.put(MysticalWorld.rl("charred_trees"), new ICondition[]{new NotCondition(new ModLoadedCondition("dynamictrees"))});
    features("stonepetal", MWTags.Biomes.HAS_STONEPETAL, GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.STONEPETAL_PATCH);
    features("wild_aubergine", MWTags.Biomes.HAS_WILD_AUBERGINE, GenerationStep.Decoration.VEGETAL_DECORATION, ModFeatures.WILD_AUBERGINE_PATCH);
  }

  private HolderSet<Biome> biomes(TagKey<Biome> tag) {
    return registryAccess.registryOrThrow(Registry.BIOME_REGISTRY).getOrCreateTag(tag);
  }

  private static MobSpawnSettings.SpawnerData spawner(RegistryEntry<? extends EntityType<?>> entity, int weight, int min, int max) {
    return new MobSpawnSettings.SpawnerData(entity.get(), weight, min, max);
  }

  private void spawns(String name, TagKey<Biome> tag, MobSpawnSettings.SpawnerData... spawners) {
    modifiers.put(MysticalWorld.rl(name), new ForgeBiomeModifiers.AddSpawnsBiomeModifier(biomes(tag), List.of(spawners)));
  }

  @SafeVarargs
  private void features(String name, TagKey<Biome> tag, GenerationStep.Decoration step, RegistryObject<PlacedFeature>... features) {
    Registry<PlacedFeature> registry = registryAccess.registryOrThrow(Registry.PLACED_FEATURE_REGISTRY);
    HolderSet<PlacedFeature> holders = HolderSet.direct(Arrays.stream(features).map(o -> registry.getOrCreateHolderOrThrow(o.getKey())).toList());
    modifiers.put(MysticalWorld.rl(name), new ForgeBiomeModifiers.AddFeaturesBiomeModifier(biomes(tag), holders, step));
  }
}
