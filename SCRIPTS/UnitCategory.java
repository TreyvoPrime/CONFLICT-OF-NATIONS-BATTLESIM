public enum UnitCategory {
    MOTORIZED_INFANTRY(
            new double[]{16, 16, 18, 22}, // HP for L1, L2, L3, L4
            new double[]{3, 4, 4, 5},     // soft attack by level (INDEX)
            new double[]{2, 2, 2, 3}      // hard attack by level (INDEX)
    );
    public final double[] hpByLevel;
    public final double[] softAttackByLevel;
    public final double[] hardAttackByLevel;

    UnitCategory(double[] hpByLevel, double[] softAttackByLevel, double[] hardAttackByLevel) {
        this.hpByLevel = hpByLevel;
        this.softAttackByLevel = softAttackByLevel;
        this.hardAttackByLevel = hardAttackByLevel;
    }

    public double getHp(int level) {
        return hpByLevel[level - 1];
    }

    public double getSoftAttackByLevel(int level) {
        return softAttackByLevel[level - 1];
    }

    public double getHardAttackByLevel(int level) {
        return hardAttackByLevel[level - 1];
    }
}