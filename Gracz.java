public enum Gracz {
    X,
    O;

    public Gracz next() {
        return this == X ? O : X;
    }
}
