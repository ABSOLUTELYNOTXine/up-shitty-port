package net.felipe.unusual_prehistory.datagen.client;

import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import java.util.concurrent.CompletableFuture;

/** Sound definitions are maintained in assets/unusual_prehistory/sounds.json. */
public class UP2SoundDefinitionsProvider implements DataProvider {
    public UP2SoundDefinitionsProvider(net.minecraft.data.PackOutput output, net.minecraftforge.common.data.ExistingFileHelper helper) { }
    @Override public CompletableFuture<?> run(CachedOutput output) { return CompletableFuture.completedFuture(null); }
    @Override public String getName() { return "Unusual Prehistory sound definitions"; }
}
