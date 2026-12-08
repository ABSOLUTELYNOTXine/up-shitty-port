package net.felipe.unusual_prehistory.registry;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.worldgen.structure.AbandonedLabStructure;
import net.felipe.unusual_prehistory.worldgen.structure.StoneFossilStructure;
import net.felipe.unusual_prehistory.worldgen.structure.ForestFossilStructure;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class UP2StructureTypes {

    public static final DeferredRegister<StructureType<?>> STRUCTURE_TYPES = DeferredRegister.create(Registries.STRUCTURE_TYPE, UnusualPrehistory2.MOD_ID);

    public static final RegistryObject<StructureType<AbandonedLabStructure>> ABANDONED_LAB = STRUCTURE_TYPES.register("abandoned_lab", () -> () -> AbandonedLabStructure.CODEC);
    public static final RegistryObject<StructureType<StoneFossilStructure>> STONE_FOSSIL = STRUCTURE_TYPES.register("stone_fossil", () -> () -> StoneFossilStructure.CODEC);
    public static final RegistryObject<StructureType<ForestFossilStructure>> FOREST_FOSSIL = STRUCTURE_TYPES.register("forest_fossil", () -> () -> ForestFossilStructure.CODEC);

}
