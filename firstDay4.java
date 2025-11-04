
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;
class first {
    public static void scanF(int e,Scanner input)//entrer les information
    {
        e=input.nextInt();
    }
    public static void afficherTableau(int []d) // affiche les tableau voulu
    {
        for(int i=0;i<d.length;i++){
            System.out.print(d[i]+" | ");
        }
    }

    public static void entrerUnTableau(int []d, Scanner input) // entre un tableau voulu
    {
        System.out.println("Entrer Les Elements du TAB: ");
        for(int i=0;i<=d.length-1;i++){
            System.out.print("d["+i+"] = " );
            d[i]=input.nextInt();
        }
    }

    public static int[] fusionTableau(int []t1,int []t2){
        int t3[]=new int[t1.length+t2.length];
        int i=0,j=0,k=0;
        for( ; ; ){
            if(t1[i]<t2[j] ){
                t3[k]=t1[i]; k++; i++;
                System.out.println("a");
                if(i==t1.length) break;
            }
            if(t1[i]>=t2[j] ){
                t3[k]=t2[j]; k++; j++;
                System.out.println("b");
                if(j==t2.length) break;
            }
        }
        if(i==t1.length){
            for(;k<t3.length;){
                t3[k]=t2[j];k++ ;j++;
                System.out.println("c");
            }
        }
        if(j==t2.length){
            for(;k<t3.length;){
                t3[k]=t1[i];k++;i++;
                System.out.println("d");
            }
        }
        return t3;
    }

    public static void insertionValeurTableau(int []t, Scanner input){
        System.out.println("\nEntrer la valeur voulue: ");
        int x= input.nextInt();
        for(int i=0;i<t.length;i++){//traverse touts les elment du tableau
            if(x>=t[i] && t[i+1]>x){//condition pour que x soit integre dans le tableau
                for(int j=t.length-1;j>i;j--){
                    t[j]=t[j-1];
                }
                t[i+1]=x;
                break;
            }
        }
    }

    public static void entrerListDinamic(ArrayList<Integer> l, Scanner input){
        System.out.println("Entrer la dimmention: ");
        int dim=input.nextInt();
        for(int i=0;i<=dim-1;i++){
            System.out.println("l["+i+"]= " );
            l.add(i,input.nextInt());
        }
    }
    public static void afficherListDinamic(ArrayList<Integer> l) // affiche les tableau voulu
    {
        for(int i=0;i<l.size();i++){
            System.out.print(l.get(i)+" | ");
        }
        System.out.println();
    }

    public static ArrayList<Integer> decalageList(ArrayList<Integer> l,int k){
        for(int i=0;i<k;i++){
            int dernierElement=l.get(l.size()-1);
            l.remove(l.size()-1);
            l.add(0,dernierElement);
        }
        return l;
    }
    public static void trieTableau(int[] tab){
        int n=tab.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(tab[j]>tab[j+1]){
                    int temp=tab[j];
                    tab[j]=tab[j+1];
                    tab[j+1]=temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        
        //System.out.print("Entrer la dimension du tableau: ");
        Scanner input= new Scanner(System.in);
        /*int Dim=input.nextInt();
        int d[]=new int[Dim];
        entrerUnTableau(d,input);
        System.out.print("Votre tableau et le suivant:        " );
        afficherTableau(d);
        int result=d[Dim-1];
        for(int i=Dim-1;i>0;i--){
            d[i]=d[i-1];
        }
        d[0]=result;
        System.out.print("\nLe tableux decaller de ladroite est: ");
        afficherTableau(d);
        //---------------------------------------------------
        System.out.println("\nEntrer les Dimmension du premier tableau: ");
        int Dim1=input.nextInt();
        int tab1[]=new int[Dim1];
        System.out.println("\nEntrer la dimmention du deuxieme tableau:");
        int Dim2=input.nextInt();
        int tab2[]=new int[Dim2];
        int Dim3=Dim2+Dim1;
        int tab3[]=new int[Dim3];
        entrerUnTableau(tab1,input);
        entrerUnTableau(tab2,input);
        int tab3[]=fusionTableau(tab1, tab2);
        fait que le tableux 3 regroupe les elment du tableux 1 et 2 trier        
        afficherTableau(tab3);
        insertionValeurTableau(tab3, input);
        afficherTableau(tab3);*/
        ArrayList l1= new ArrayList<>(); //declaration dune liste generique avec tt type int/boolean/float/char
        LinkedList<Integer> l2=new LinkedList<>();
        entrerListDinamic(l1, input);
        

        
        /*l1.add(5); l1.add("Bonjour"); l1.add(true); l1.add(9);
        int X1=l1.get(0); int X2.get(3);*/

        input.close();
    }
}
