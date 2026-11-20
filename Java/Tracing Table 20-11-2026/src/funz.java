public class funz {
    String x = "ciao";


    void calculate (int l){
        int x=1;
        int y=0;
        for (int i = 0; i < l; i++) {
            y+=1;
            x*=y;
        }

    }




    String elabora (String x){
        String y= "";
        for (int i = x.length()-1; i >=0 ; i--) {
            y+=x.charAt(i);
        }
        return y;
    }





    int elabora2 (int x){
        int y = 0;
        while(x>0){
            y = y*10 + x%10;
            x/=10;
        }
        return y;
    }

}
