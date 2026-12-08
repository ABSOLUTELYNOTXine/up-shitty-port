package net.felipe.unusual_prehistory.recipe;

import com.google.gson.JsonObject;
import net.felipe.unusual_prehistory.registry.UP2Blocks;
import net.felipe.unusual_prehistory.registry.UP2RecipeTypes;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.Level;

import javax.annotation.Nullable;

public record TransmogrificationRecipe(
        ResourceLocation id,
        Ingredient ingredient,
        ItemStack result,
        float experience,
        int processingTime
) implements Recipe<Container> {

    @Override
    public ResourceLocation getId() {
        return this.id;
    }

    @Override
    public boolean matches(Container input, Level level) {
        return this.ingredient.test(input.getItem(0));
    }

    @Override
    public ItemStack assemble(Container input, RegistryAccess registries) {
        return this.result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(this.ingredient);
        return list;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registries) {
        return this.result;
    }

    @Override
    public RecipeType<?> getType() {
        return UP2RecipeTypes.TRANSMOGRIFICATION.get();
    }

    @Override
    public ItemStack getToastSymbol() {
        return new ItemStack(UP2Blocks.TRANSMOGRIFIER.get());
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return UP2RecipeTypes.TRANSMOGRIFICATION_SERIALIZER.get();
    }

    public interface Factory {
        TransmogrificationRecipe create(
                ResourceLocation id,
                Ingredient ingredient,
                ItemStack result,
                float experience,
                int processingTime
        );
    }

    public static class Serializer implements RecipeSerializer<TransmogrificationRecipe> {

        private final Factory factory;

        public Serializer(Factory factory) {
            this.factory = factory;
        }

        @Override
        public TransmogrificationRecipe fromJson(
                ResourceLocation id,
                JsonObject json
        ) {
            Ingredient ingredient = Ingredient.fromJson(json.get("input"));
            ItemStack result = ShapedRecipe.itemStackFromJson(
                    json.getAsJsonObject("output")
            );

            float experience = json.has("experience")
                    ? json.get("experience").getAsFloat()
                    : 0.0F;

            int time = json.has("processing_time")
                    ? json.get("processing_time").getAsInt()
                    : 1200;

            return this.factory.create(
                    id, ingredient, result, experience, time
            );
        }

        @Nullable
        @Override
        public TransmogrificationRecipe fromNetwork(
                ResourceLocation id,
                FriendlyByteBuf buffer
        ) {
            Ingredient ingredient = Ingredient.fromNetwork(buffer);
            ItemStack result = buffer.readItem();
            float experience = buffer.readFloat();
            int time = buffer.readVarInt();

            return this.factory.create(
                    id, ingredient, result, experience, time
            );
        }

        @Override
        public void toNetwork(
                FriendlyByteBuf buffer,
                TransmogrificationRecipe recipe
        ) {
            recipe.ingredient.toNetwork(buffer);
            buffer.writeItem(recipe.result);
            buffer.writeFloat(recipe.experience);
            buffer.writeVarInt(recipe.processingTime);
        }
    }
}
