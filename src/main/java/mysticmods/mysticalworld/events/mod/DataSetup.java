package mysticmods.mysticalworld.events.mod;

import mysticmods.mysticalworld.MysticalWorld;
import mysticmods.mysticalworld.gen.BiomeModifierGenerator;
import mysticmods.mysticalworld.gen.BiomeTagGenerator;
import mysticmods.mysticalworld.gen.LootTableGenerator;
import mysticmods.mysticalworld.gen.PotionTagGenerator;
import mysticmods.mysticalworld.init.ModRecipes;
import mysticmods.mysticalworld.integration.DTIntegration;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import noobanidus.libs.noobutil.recipe.UniqueShapelessRecipe;

@Mod.EventBusSubscriber(modid = MysticalWorld.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataSetup {
  @SubscribeEvent
  public static void onDataGen(GatherDataEvent event) {
    if (event.includeServer()) {
      UniqueShapelessRecipe.setStoredSerializer(ModRecipes.UNIQUE_SHAPELESS_RECIPE.get());
      event.getGenerator().addProvider(true, new LootTableGenerator(event.getGenerator()));
      event.getGenerator().addProvider(true, new PotionTagGenerator(event.getGenerator(), event.getExistingFileHelper()));
      event.getGenerator().addProvider(true, new BiomeTagGenerator(event.getGenerator(), event.getExistingFileHelper()));
      event.getGenerator().addProvider(true, BiomeModifierGenerator.create(event.getGenerator(), event.getExistingFileHelper()));
      if (ModList.get().isLoaded("dynamictrees")) {
        DTIntegration.INSTANCE.gatherData(event);
      } else {
        throw new IllegalStateException("You can't generate the data without having the data to generate! No Dynamic Trees will override the other tags.");
      }
    }
  }
}
