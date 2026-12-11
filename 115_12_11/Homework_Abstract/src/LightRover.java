public class LightRover extends Rover {
    public LightRover(int energy, int samples) {
        super(energy, samples);
    }

    // 定義exploreYield()
    @Override
    protected int exploreYield() {
        return 1;
    }
}
