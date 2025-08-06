public class Triangle {
        int a;
        int b;
        int c;

        public void area(int a, int b, int c) {
            this.a = a;
            this.b = b;
            this.c = c;

            int s = (this.a + this.b + this.c) / 2;
            int temp = s * (s - this.a) * (s - this.b) * (s - this.c);

            if (temp <= 0) {
                System.out.println("bul sandar menen uch burchtuk tuzo albaicin");
                return;
            }

            int area = (int) Math.sqrt(temp);
            System.out.println("uch burchtuktun ainty: " + area);
}

}





