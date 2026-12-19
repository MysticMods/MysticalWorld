package mysticmods.mysticalworld.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class MobConfig extends AbstractConfig {

  protected String name;

  public MobConfig(String name) {
    super();
    this.name = name;
  }

  protected void preApply(ForgeConfigSpec.Builder builder) {
  }

  protected void doApply(ForgeConfigSpec.Builder builder) {
    builder.comment(name + " spawn config.").push(name + "_spawn");
  }

  protected void postApply(ForgeConfigSpec.Builder builder) {
    builder.pop();
  }

  @Override
  public void apply(ForgeConfigSpec.Builder builder) {
    preApply(builder);
    doApply(builder);
    postApply(builder);
  }

  @Override
  public void reset() {
  }
}
