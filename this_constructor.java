class calculator {
    void add(){
        int a = 10;
        int b = 20;
        System.out.println(a+b);
    }
    void display(){
        this.add();
    }
    public static void main(String[] args){
        calculator c1 = new calculator();
        c1.diaplay();
    }
}
