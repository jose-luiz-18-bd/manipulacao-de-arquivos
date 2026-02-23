import br.com.persistence.FilePersistence;
import br.com.persistence.IOFilePersistence;
import br.com.persistence.NIOFilePersistence;

import java.io.IOException;
public class Main {
    public static void main(String[] args) throws IOException {

//        FilePersistence persistence = new IOFilePersistence("user.csv");
       FilePersistence persistence = new NIOFilePersistence("user.csv");

        System.out.println("===================================(ADD JOSÉ)============================================");
        System.out.println(persistence.write("Jose Luiz; zeluiz@gmail.com; 18/03/1984;"));

        System.out.println("===================================(ADD PIETRO)==========================================");
        System.out.println(persistence.write("Pietro; pieetro@gmail.com; 07/11/2011;"));

        System.out.println("=====================================(ADD MELISSA)========================================");
        System.out.println(persistence.write("Melissa; melissa@gmail.com; 10/08/2013;"));

        System.out.println("=====================================(ADD ELOISA)========================================");
        System.out.println(persistence.write("Eloisa; eloisa@gmail.com; 10/08/2013;"));

        System.out.println("==============================(LISTANDO TODOS)===========================================");
        System.out.println(persistence.findAll());

        System.out.println("================================(REMOVENDO ELOISA)=======================================");
        System.out.println(persistence.remove("Eloisa"));

         System.out.println("==============================(LISTANDO TODOS)===========================================");
         System.out.println(persistence.findAll());

        System.out.println("==============================(ENCONTRANDO POR SENTENÇA)=================================");
        System.out.println(persistence.findBy("Melissa"));

        System.out.println("==============================(ENCONTRANDO POR SENTENÇA)=================================");
        System.out.println(persistence.findBy("Ricardo"));

        System.out.println("===============================(ENCONTRANDO POR SENTENÇA)================================");
        System.out.println(persistence.findBy("1984"));

        System.out.println("================================(REMOVENDO ELOISA)=======================================");
        System.out.println(persistence.remove("Eloisa"));

        System.out.println("================================(ENCONTRANDO POR SENTENÇA)===============================");
        System.out.println(persistence.findBy("Eloisa"));

        System.out.println("================================(SUBSTITUINDO CONTEÚDOS)=================================");
        System.out.println(persistence.replace("Jose Luiz; zeluiz@gmail.com; 18/03/1984",
                "Eloisa; heloisa@gmail.com; 02/08/1984"));

        System.out.println("==============================(LISTANDO TODOS)===========================================");
        System.out.println(persistence.findAll());

    }
}