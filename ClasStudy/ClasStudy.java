package ClasStudy;
public class ClasStudy {
    public static void main(String args[]){
        try{
            int a=10/0;
        }
        catch(ArithmeticException e){
            //System.out.println("除零异常");
            //System.out.println(e.toString());
        }
        int[] arr=new int[]{5,9,8};
        for(int i:arr){
            //System.out.print(i);
        }
        int[][] sourcearray;
        sourcearray=new int[10][];
        int[] unit;
        for(int i=0;i<10;i++){
            sourcearray[i]=new int[1];
            sourcearray[i][0]=i;
        }
        System.out.println("SourceArray is");
        for(int i=0;i<10;i++){
            System.out.print(sourcearray[i][0]+" ");
        }
        System.out.printf("\n");

        int[][] destarray;
        destarray=new int[10][];
        int[] unit2;
        for(int i=0;i<10;i++){
            //深拷贝：
            destarray[i]=new int[1];
            destarray[i]=sourcearray[i];
        }
        System.out.println("DestArray is");
                for(int i=0;i<10;i++){
            System.out.print(destarray[i][0]+" ");
        }
        System.out.printf("\n");
        destarray[5][0]=11111;
         System.out.println("The new DestArray is");
                for(int i=0;i<10;i++){
            System.out.print(destarray[i][0]+" ");
        }
        System.out.printf("\n");
    }
    
}
