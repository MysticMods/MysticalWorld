package mysticmods.mysticalworld.events.forge.global;

import mysticmods.mysticalworld.MysticalWorld;
import mysticmods.mysticalworld.loot.modifiers.AddLootTableModifier;
import mysticmods.mysticalworld.loot.modifiers.GrassDropModifier;
import mysticmods.mysticalworld.loot.modifiers.SilkwormEggModifier;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;

// Information for determining how to do the following derived from ImmersiveEngineering from the file:
// https://github.com/BluSunrize/ImmersiveEngineering/blob/1.15/src/main/java/blusunrize/immersiveengineering/common/util/loot/GrassDrops.java
// While the code is not specifically copied from that, credit for the solution belongs to the Immersive Engineering team.
@Mod.EventBusSubscriber(modid = MysticalWorld.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class LootModifiersHandler {
  @SubscribeEvent
  public static void registerModifiers(RegisterEvent event) {
    event.register(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, helper -> {
      helper.register(MysticalWorld.rl("aubergine_seed_drops"), GrassDropModifier.CODEC);
      helper.register(MysticalWorld.rl("silkworm_egg_drops"), SilkwormEggModifier.CODEC);
      helper.register(MysticalWorld.rl("add_loot_table"), AddLootTableModifier.CODEC);
    });
  }
}
