package mysticmods.mysticalworld.integration.patchouli.api;

import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.text.WordUtils;
import vazkii.patchouli.api.IComponentProcessor;
import vazkii.patchouli.api.IVariable;
import vazkii.patchouli.api.IVariableProvider;

import java.util.List;

@SuppressWarnings("unused")
public class AnimalSpawnInfo implements IComponentProcessor {
  private record SpawnInfo(int min, int max, String biomes) {
  }

  private String animalName;
  private SpawnInfo animal;

  @Override
  public void setup(IVariableProvider iVariableProvider) {
    String name = iVariableProvider.get("animal").asString();
    this.animalName = name;
    switch (name) {
      case "deer" -> this.animal = new SpawnInfo(2, 4, "Forests, taigas, plains and cold biomes");
      case "frog" -> this.animal = new SpawnInfo(2, 4, "Swamps, jungles, rivers and beaches");
      case "sprout" -> this.animal = new SpawnInfo(1, 2, "Forests, jungles, rivers, beaches and swamps");
      case "beetle" -> this.animal = new SpawnInfo(2, 4, "Forests, jungles, swamps and plains");
      case "fennec" -> this.animal = new SpawnInfo(1, 3, "Deserts, badlands and savannas");
      case "endermini" -> this.animal = new SpawnInfo(1, 2, "The End");
      case "lava_cat" -> this.animal = new SpawnInfo(1, 1, "The Nether");
      case "owl" -> this.animal = new SpawnInfo(1, 3, "Forests, taigas, mountains and cold biomes");
      case "hell_sprout" -> this.animal = new SpawnInfo(1, 2, "The Nether");
      case "duck" -> this.animal = new SpawnInfo(1, 4, "Rivers, beaches, swamps and wet biomes");
      case "clam" -> this.animal = new SpawnInfo(1, 1, "Oceans, rivers, beaches and swamps");
      default -> this.animal = null;
    }
  }

  @Override
  public IVariable process(String s) {
    if (this.animal == null && !animalName.equals("squid")) return null;
    if (s.startsWith("groupSize")) {
      if (animalName.equals("squid")) {
        return IVariable.wrap("Standard group sizes.");
      } else {
        return IVariable.wrap(String.format("Groups of: %d-%d", animal.min(), animal.max()));
      }
    }
    if (s.startsWith("biomes")) {
      if (animalName.equals("squid")) {
        return IVariable.wrap("Default biomes.");
      } else {
        return IVariable.wrap("Biomes: " + animal.biomes());
      }
    }
    if (s.startsWith("title")) {
      if (this.animalName.contains("_")) {
        return IVariable.wrap(WordUtils.capitalize(this.animalName.replace("_", " ")));
      }
      return IVariable.wrap(WordUtils.capitalize(this.animalName.toLowerCase()));
    }
    if (s.startsWith("item")) {
      List<ItemStack> drops = StandardDrops.getDrops(animalName);
      int index = Integer.parseInt(s.replace("item", "")) - 1;
      if (index < drops.size()) {
        return IVariable.from(drops.get(index));
      } else {
        return IVariable.from(ItemStack.EMPTY);
      }
    }
    return null;
  }
}
