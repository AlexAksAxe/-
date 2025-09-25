public class task1 {
    enum Season {
        win(-10),
        spring(10),
        sum(25){
            @Override
            public String getDescription() {
                return "Тёплое время года";
            }
        },
        aut(5);
        private final int temp;
        Season(int temp){this.temp=temp;}
        public int getTemp(){return temp;}
        public String getDescription() {
            return "Холодное время года";
        }

    }

    public static void main(String[] args){
        Season fav=Season.sum;
        System.out.println("Любимое время года "+fav);
        System.out.println("Средняя температура "+fav.getTemp());
        System.out.println("Описание "+fav.getDescription());
        printLove(fav);
        System.out.println("Все времена года ");

        for(Season s:Season.values()){
            System.out.println(s+" "+s.getTemp()+" "+s.getDescription());
        }
    }

    public static void printLove(Season s){
        switch(s){
            case win: System.out.println("Я люблю зиму"); break;
            case spring: System.out.println("Я люблю весну"); break;
            case sum: System.out.println("Я люблю лето"); break;
            case aut: System.out.println("Я люблю осень"); break;
        }
    }
}
