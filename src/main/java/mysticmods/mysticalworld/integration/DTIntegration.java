package mysticmods.mysticalworld.integration;

import com.ferreusveritas.dynamictrees.api.GatherDataHelper;
import com.ferreusveritas.dynamictrees.api.registry.RegistryHandler;
import com.ferreusveritas.dynamictrees.data.provider.DTBlockTagsProvider;
import com.ferreusveritas.dynamictrees.data.provider.DTItemTagsProvider;
import mysticmods.mysticalworld.MysticalWorld;
import mysticmods.mysticalworld.gen.OptionalTagsProvider;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.fml.ModList;

public class DTIntegration {

    public static final String MOD_ID = "dynamictrees";

    private static boolean isDTLoaded() {
        return ModList.get().isLoaded(MOD_ID);
    }

    public static final DTIntegration INSTANCE = isDTLoaded() ? new DTIntegration() : new DTIntegration.None();

    private static final class None extends DTIntegration {

        @Override
        public void load() {
        }

        @Override
        public void gatherData(GatherDataEvent event) {
        }

    }

    public void load() {
        RegistryHandler.setup(MysticalWorld.MODID);
    }

    public void gatherData(GatherDataEvent event) {

        DataGenerator generator = event.getGenerator();
        DTBlockTagsProvider blockTags = new DTBlockTagsProvider(generator, MysticalWorld.MODID, event.getExistingFileHelper());
        DTItemTagsProvider itemTags = new DTItemTagsProvider(generator, MysticalWorld.MODID, blockTags, event.getExistingFileHelper());
        generator.addProvider(event.includeServer(), new OptionalTagsProvider(blockTags));
        generator.addProvider(event.includeServer(), new OptionalTagsProvider(itemTags));
        GatherDataHelper.gatherLootData(MysticalWorld.MODID, event);
    }

}
