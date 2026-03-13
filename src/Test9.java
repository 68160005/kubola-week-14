public class Test9 {
    public static void main(String args[]){
        Animal a = new Animal();
        Mammal m = new Mammal();
        Reptile r = new Reptile();
        Dog d = new Dog();

        System.out.println(m instanceof Animal);
        System.out.println(d instanceof Mammal);
        System.out.println(d instanceof Animal);
        System.out.println(m instanceof Dog);
        System.out.println(a instanceof Dog);
        System.out.println(a instanceof Mammal);
        System.out.println(r instanceof Mammal);
        System.out.println(r instanceof Animal);
        System.out.println(r instanceof Reptile);
        System.out.println(r instanceof Dog);
    }
}
