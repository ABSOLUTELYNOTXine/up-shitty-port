package net.felipe.unusual_prehistory.registry;

import net.felipe.unusual_prehistory.UnusualPrehistory2;
import net.felipe.unusual_prehistory.worldgen.structure.piece.AbandonedLabStructurePiece;
import net.felipe.unusual_prehistory.worldgen.structure.piece.ForestFossilStructurePiece;
import net.felipe.unusual_prehistory.worldgen.structure.piece.StoneFossilStructurePiece;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

public class UP2StructurePieceTypes {

    public static final DeferredRegister<StructurePieceType> STRUCTURE_PIECE_TYPES = DeferredRegister.create(Registries.STRUCTURE_PIECE, UnusualPrehistory2.MOD_ID);

    public static final RegistryObject<StructurePieceType> ABANDONED_LAB_PIECE = STRUCTURE_PIECE_TYPES.register("abandoned_lab_piece", () -> AbandonedLabStructurePiece::new);
    public static final RegistryObject<StructurePieceType> STONE_FOSSIL_PIECE = STRUCTURE_PIECE_TYPES.register("stone_fossil_piece", () -> StoneFossilStructurePiece::new);
    public static final RegistryObject<StructurePieceType> FOREST_FOSSIL_PIECE = STRUCTURE_PIECE_TYPES.register("forest_fossil_piece", () -> ForestFossilStructurePiece::new);

}
