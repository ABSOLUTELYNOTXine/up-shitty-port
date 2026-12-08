package net.felipe.unusual_prehistory.registry;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.worldgen.structure.processor.AbandonedLabProcessor;
import net.felipe.unusual_prehistory.worldgen.structure.processor.ForestFossilProcessor;
import net.felipe.unusual_prehistory.worldgen.structure.processor.StoneFossilProcessor;
import net.felipe.unusual_prehistory.worldgen.structure.processor.MatrixProcessor;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class UP2StructureProcessorTypes {

    public static final DeferredRegister<StructureProcessorType<?>> STRUCTURE_PROCESSOR_TYPES = DeferredRegister.create(Registries.STRUCTURE_PROCESSOR, UnusualPrehistory2.MOD_ID);

    public static final RegistryObject<StructureProcessorType<AbandonedLabProcessor>> ABANDONED_LAB_PROCESSOR = STRUCTURE_PROCESSOR_TYPES.register("abandoned_lab_processor", () -> () -> AbandonedLabProcessor.CODEC);
    public static final RegistryObject<StructureProcessorType<MatrixProcessor>> MATRIX_PROCESSOR = STRUCTURE_PROCESSOR_TYPES.register("matrix_processor", () -> () -> MatrixProcessor.CODEC);
    public static final RegistryObject<StructureProcessorType<StoneFossilProcessor>> STONE_FOSSIL_PROCESSOR = STRUCTURE_PROCESSOR_TYPES.register("stone_fossil_processor", () -> () -> StoneFossilProcessor.CODEC);
    public static final RegistryObject<StructureProcessorType<ForestFossilProcessor>> FOREST_FOSSIL_PROCESSOR = STRUCTURE_PROCESSOR_TYPES.register("forest_fossil_processor", () -> () -> ForestFossilProcessor.CODEC);

}
