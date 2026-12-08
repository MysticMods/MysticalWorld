package mysticmods.mysticalworld.integration.patchouli.api;

import mysticmods.mysticalworld.MysticalWorld;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.*;

public class StandardDrops {
  private static final Map<String, List<ResourceLocation>> DROPS = new HashMap<>();
  private static final Map<String, List<ItemStack>> DROP_ITEMS = new HashMap<>();

  static {
    DROPS.put("beetle", Arrays.asList(MysticalWorld.rl("carapace"), new ResourceLocation("minecraft", "slime_ball")));
    DROPS.put("deer", Arrays.asList(new ResourceLocation("minecraft", "leather"), MysticalWorld.rl("venison"), MysticalWorld.rl("antlers")));
    DROPS.put("endermini", Arrays.asList(MysticalWorld.rl("young_pearl")));
    DROPS.put("frog", Arrays.asList(new ResourceLocation("minecraft", "slime_ball")));
    DROPS.put("lava_cat", Arrays.asList(new ResourceLocation("minecraft", "obsidian"), new ResourceLocation("minecraft", "cobblestone")));
    DROPS.put("owl", Arrays.asList(new ResourceLocation("minecraft", "feather")));
    DROPS.put("silkworm", Arrays.asList(MysticalWorld.rl("silkworm_egg")));
    DROPS.put("fennec", Arrays.asList(MysticalWorld.rl("pelt")));
    DROPS.put("sprout", Arrays.asList(new ResourceLocation("minecraft", "melon_slice"), MysticalWorld.rl("aubergine"), new ResourceLocation("minecraft", "beetroot"), new ResourceLocation("minecraft", "potato")));
    DROPS.put("hell_sprout", Arrays.asList(new ResourceLocation("minecraft", "nether_wart")));
    DROPS.put("squid", Arrays.asList(MysticalWorld.rl("raw_squid")));
    DROPS.put("duck", Arrays.asList(new ResourceLocation("minecraft", "feather")));
    DROPS.put("clam", Arrays.asList(new ResourceLocation("minecraft", "ender_pearl"), MysticalWorld.rl("lustrous_pearl")));
  }

  public static List<ItemStack> getDrops(String name) {
    return DROP_ITEMS.computeIfAbsent(name, (s) -> {
      List<ItemStack> result = new ArrayList<>();
      List<ResourceLocation> data = DROPS.get(name);
      if (data != null && !data.isEmpty()) {
        for (ResourceLocation rl : data) {
          Item item = ForgeRegistries.ITEMS.getValue(rl);
          if (item != null) {
            result.add(new ItemStack(item));
          }
        }
      }

      return result;
    });
  }
}
