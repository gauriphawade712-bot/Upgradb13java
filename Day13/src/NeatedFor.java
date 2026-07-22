public class NeatedFor {
    public static void main(String []args){
        for (int i=1;i<=3;i++)   //111122223333
        {
            for(int j=1;j<=4;j++){   //12341234
            System.out.println("sheep"+ i+ ","+j);  // 1,2
                                                     //1,3
        }                                             //1,4
        }
    }
}
