package gg.mxr.client.performance;

public enum PerformanceProfile {
    BALANCED("Balanced", 12, 8, 0.75, 2, "DECREASED"),
    HIGH_FPS("High FPS", 8, 4, 0.50, 1, "MINIMAL"),
    LOW_MEMORY("Low Memory", 6, 3, 0.35, 0, "MINIMAL"),
    POTATO("Maximum Performance", 4, 2, 0.25, 0, "MINIMAL");

    private final String label;
    private final int renderDistance;
    private final int simulationDistance;
    private final int biomeBlend;
    private final double entityDistance;
    private final String particleMode;

    PerformanceProfile(String label, int renderDistance, int simulationDistance,
                       double entityDistance, int biomeBlend, String particleMode) {
        this.label = label;
        this.renderDistance = renderDistance;
        this.simulationDistance = simulationDistance;
        this.entityDistance = entityDistance;
        this.biomeBlend = biomeBlend;
        this.particleMode = particleMode;
    }
    public String label() { return label; }
    public int renderDistance() { return renderDistance; }
    public int simulationDistance() { return simulationDistance; }
    public double entityDistance() { return entityDistance; }
    public int biomeBlend() { return biomeBlend; }
    public String particleMode() { return particleMode; }
}
