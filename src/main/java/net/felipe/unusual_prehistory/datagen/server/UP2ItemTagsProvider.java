package net.felipe.unusual_prehistory.datagen.server;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.registry.UP2Items;
import net.felipe.unusual_prehistory.tags.UP2ItemTags;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.Tags;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class UP2ItemTagsProvider extends ItemTagsProvider {

	private static final TagKey<Item> BUCKETS_ENTITY_WATER =
			TagKey.create(
					Registries.ITEM,
					new ResourceLocation("c", "buckets/entity_water")
			);

	public UP2ItemTagsProvider(PackOutput output, CompletableFuture<Provider> provider, CompletableFuture<TagLookup<Block>> lookup, ExistingFileHelper helper) {
		super(output, provider, lookup, UnusualPrehistory2.MOD_ID, helper);
	}

	@Override
	protected void addTags(Provider provider) {

		this.tag(UP2ItemTags.TRANSMOGRIFIER_FUEL).add(UP2Items.ORGANIC_OOZE.get());

		this.tag(Tags.Items.SLIMEBALLS).add(UP2Items.ORGANIC_OOZE.get());

		this.tag(BUCKETS_ENTITY_WATER).add(UP2Items.AMMONITE_BUCKET.get());
	}
}
