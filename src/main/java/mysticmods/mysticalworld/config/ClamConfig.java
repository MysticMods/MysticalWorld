package mysticmods.mysticalworld.config;

import net.minecraftforge.common.ForgeConfigSpec;


public class ClamConfig extends MobConfig {
  protected ForgeConfigSpec.IntValue configEnderChance;
  protected ForgeConfigSpec.IntValue configMaxAge;
  protected ForgeConfigSpec.IntValue configInitialAge;

  private final int defaultEnderChance;
  private final int defaultMaxAge;
  private final int defaultInitialAge;

  public ClamConfig(String name, int enderChance, int initialAge, int maxAge) {
    super(name);
    this.defaultEnderChance = enderChance;
    this.defaultInitialAge = initialAge;
    this.defaultMaxAge = maxAge;
  }

  public int getEnderChance() {
    return configEnderChance.get();
  }

  public int getInitialAge() {
    return configInitialAge.get();
  }

  public int getMaxAge() {
    return configMaxAge.get();
  }

  @Override
  protected void doApply(ForgeConfigSpec.Builder builder) {
    super.doApply(builder);
    configEnderChance = builder.comment("the chance of a clam spawning as an ender clam [0 to disable ender clams]").defineInRange("enderChance", defaultEnderChance, 0, Integer.MAX_VALUE);
    configInitialAge = builder.comment("the upper value of initial age for a clam").defineInRange("initialAge", defaultInitialAge, 0, Integer.MAX_VALUE);
    configMaxAge = builder.comment("the max age for a clam").defineInRange("maxAge", defaultMaxAge, 0, Integer.MAX_VALUE);
  }
}
