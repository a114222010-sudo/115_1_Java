// 類別：Rover（探測車）
// 意義：所有探測車的共同抽象父類別，保存能源、樣本數與行動次數，並定義共同行動流程。
public abstract class Rover implements SampleSource {
    private int energy;
    private int samples;
    private int actionCount;
    private boolean stopped;

    public Rover(int energy, int samples) {
        this.energy = energy;
        this.samples = samples;
        this.actionCount = 0;
        this.stopped = false;
    }

    public int getEnergy() { return energy; }

    // TODO 3b：加上 @Override，表示實作 SampleSource 介面的方法。
    @Override
    public int getSamples() { return samples; }

    public int getActionCount() { return actionCount; }
    public boolean isStopped() { return stopped; }
    public void stop() { stopped = true; }
    public boolean isSuccess() { return samples >= 10; }
    public boolean isExhausted() { return energy == 0; }

    public String execute(int command) {
        if (isStopped()) { return "任務已停止"; }
        switch (command) {
            case 1: return explore();
            case 2: return scan();
            case 3: return charge();
            case 0: return "返回";
            default: return "無效指令";
        }
    }

    protected boolean spendEnergy(int amount) {
        if (amount <= 0 || amount > energy) { return false; }
        energy -= amount;
        return true;
    }

    protected void addSamples(int amount) { if (amount > 0) { samples += amount; } }
    protected void countAction() { actionCount++; }

    protected abstract int exploreYield();

    private String explore() {
        if (!spendEnergy(6)) { return "能源不足"; }
        addSamples(exploreYield());
        countAction();
        return "成功";
    }

    private String scan() {
        if (!spendEnergy(2)) { return "能源不足"; }
        addSamples(1);
        countAction();
        return "成功";
    }

    private String charge() {
        if (energy == 20) { return "能源已滿"; }
        energy += 5;
        if (energy > 20) { energy = 20; }
        actionCount++;
        return "成功";
    }
}
