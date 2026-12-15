public class LinearSearchString{
    public static void main(String[]args){
        
        String name="Sakshi";
        char target='k';
        boolean ans=Linearseacrh(name,target);
        System.out.println(ans);

    }
    static boolean Linearseacrh(String name,char target){
        if(name.length()==0){
            return false;
        }
        for(int i=0;i<name.length();i++){
            if(name.charAt(i)==target){
                return true;   
            }
        }
        return false;
    }

}