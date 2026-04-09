class EvNum extends Thread {
    @Override
    public void run() {
        for (int i = 2; i <= 1000; i ++) {
            if (i % 2 == 0) {
                System.out.println("Even: " + i);
            }
        }
    }
}
