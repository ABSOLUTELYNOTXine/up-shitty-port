package net.felipe.unusual_prehistory;

import net.felipe.unusual_prehistory.datagen.client.UP2BlockStateProvider;
import net.felipe.unusual_prehistory.datagen.client.UP2ItemModelProvider;
import net.felipe.unusual_prehistory.datagen.client.UP2LanguageProvider;
import net.felipe.unusual_prehistory.datagen.client.UP2SoundDefinitionsProvider;
import net.felipe.unusual_prehistory.datagen.server.UP2BlockTagsProvider;
import net.felipe.unusual_prehistory.datagen.server.UP2ItemTagsProvider;
import net.felipe.unusual_prehistory.registry.*;
import net.felipe.unusual_prehistory.util.ClientProxy;
import net.felipe.unusual_prehistory.util.CommonProxy;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;

@Mod(UnusualPrehistory2.MOD_ID)
public class UnusualPrehistory2 {

    public static final String MOD_ID = "unusual_prehistory";
    public static final CommonProxy PROXY = DistExecutor.unsafeRunForDist(() -> ClientProxy::new, () -> CommonProxy::new);

    public static ResourceLocation location(String path) {
        return new ResourceLocation(MOD_ID, path.toLowerCase(Locale.ROOT));
    }

    public UnusualPrehistory2(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();

        UP2Entities.ENTITY_TYPES.register(modEventBus);
        UP2Items.ITEMS.register(modEventBus);
        UP2Blocks.BLOCKS.register(modEventBus);
        UP2BlockEntityTypes.BLOCK_ENTITY_TYPES.register(modEventBus);
        UP2Menus.MENU.register(modEventBus);
        UP2RecipeTypes.RECIPE_TYPES.register(modEventBus);
        UP2RecipeTypes.RECIPE_SERIALIZERS.register(modEventBus);
        UP2SoundEvents.SOUND_EVENT.register(modEventBus);
        UP2ParticleTypes.PARTICLE_TYPES.register(modEventBus);
        UP2StructureTypes.STRUCTURE_TYPES.register(modEventBus);
        UP2StructurePieceTypes.STRUCTURE_PIECE_TYPES.register(modEventBus);
        UP2StructureProcessorTypes.STRUCTURE_PROCESSOR_TYPES.register(modEventBus);
        UP2CreativeTabs.CREATIVE_MODE_TAB.register(modEventBus);
        modEventBus.addListener(this::dataSetup);
    }

    private void dataSetup(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();
        ExistingFileHelper helper = event.getExistingFileHelper();

        boolean server = event.includeServer();
        boolean client = event.includeClient();

        UP2BlockTagsProvider blockTags = new UP2BlockTagsProvider(output, provider, helper);
        generator.addProvider(server, blockTags);
        generator.addProvider(server, new UP2ItemTagsProvider(output, provider, blockTags.contentsGetter(), helper));

        generator.addProvider(client, new UP2ItemModelProvider(output, helper));
        generator.addProvider(client, new UP2BlockStateProvider(output, helper));
        generator.addProvider(client, new UP2LanguageProvider(output));
        generator.addProvider(client, new UP2SoundDefinitionsProvider(output, helper));
    }
}
