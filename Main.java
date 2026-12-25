class Main {
    public static void main(String[] args) {
        String s = "Java is easy";
        String[] words = s.split(" ");

        for(String word : words) {
            System.out.print(new StringBuilder(word).reverse() + " ");
        }
    }
}
