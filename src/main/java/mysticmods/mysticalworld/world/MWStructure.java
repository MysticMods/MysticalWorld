package mysticmods.mysticalworld.world;

// TODO:
public class MWStructure { //extends StructureFeature<JigsawConfiguration> {

  public MWStructure() {
    /*    super(JigsawConfiguration.CODEC, MWStructure::createPiecesGenerator, PostPlacementProcessor.NONE);*/
  }

/*  @Override
  public GenerationStep.Decoration step() {
    return GenerationStep.Decoration.SURFACE_STRUCTURES;
  }

  @NotNull
  public static Optional<PieceGenerator<JigsawConfiguration>> createPiecesGenerator(PieceGeneratorSupplier.Context<JigsawConfiguration> context) {
    BlockPos position = context.chunkPos().getMiddleBlockPosition(0);
    int maxY = context.chunkGenerator().getFirstFreeHeight(position.getX(), position.getZ(), Heightmap.Types.WORLD_SURFACE_WG, context.heightAccessor());
    position = position.above(maxY);

    return JigsawPlacement.addPieces(
        context,
        PoolElementStructurePiece::new,
        position,
        false,
        false
    );
  }*/
}
