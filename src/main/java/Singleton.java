
//eager loading
//class Judge{
// final keyword-  means Once assigned, its value cannot be changed.
//    public static final Judge judge = new Judge();
//
//    private Judge(){}
//
//    public static Judge getInstance(){
//        return judge;
//    }
//
//}

//lazy loading
//class Judge{
//    public static  Judge judge;
//
//    private Judge(){}
//
//    public static Judge getInstance(){
//        if(judge == null){
//            judge= new Judge();
//        }
//        return judge;
//    }
//
//}

//Synchronized keyword
//class Judge{
//    public static  Judge judge;
//
//    private Judge(){}
//
//    public static synchronized Judge  getInstance(){
//        if(judge == null){
//            judge= new Judge();
//        }
//        return judge;
//    }
//
//}


// double locking
class Judge{
    // volatile keyword- volatile is used in multithreading to ensure that changes made to a shared variable by one thread are visible to other threads.

    public static volatile Judge judge;

    private Judge(){}

    public static  Judge  getInstance(){
        if(judge == null){
            synchronized (Judge.class){
                if(judge == null){
                    judge= new Judge();
                }
            }
        }
        return judge;
    }

}



public class Singleton {
    public static void main(String[] args){

        Judge j1= Judge.getInstance();
        Judge j2= Judge.getInstance();
        System.out.println(j1);
        System.out.println(j2);
    }
}
