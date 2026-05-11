import fsmpaket.Directory;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import hddpaket.HDDManager;

public class KernelLogic {

    Kernel k;

    public KernelLogic(Kernel k){
        this.k=k;
    }


    /*Salje putanju trenutnog direktorijuma*/
    public static String getPath(Directory dir) {
        StringBuilder path = new StringBuilder();

        while (dir != null) {
            path.insert(0, dir.getName());
            dir = dir.getParent();
            if (dir != null) {
                path.insert(0, "/");
            }
        }

        return path.toString();
    }


    /*prelazak u sledeci direktorijum*/
    public Directory handleCD(String target,Directory currentDirectory){

        Directory next=currentDirectory.getSubDirectory(target);
        if(next!=null){
            return next;
        }else{
            System.out.println("Folder nije pronadjen:!");
            return currentDirectory;
        }


    }
    /*BRISANJE SVIH DOTOTEKA KOJE SE NALAZE U PODFOLDERIMA IZ MEMORJISKIM BLOKOVA*/
    public void removeOstatak(String obrisaniFolder,String path,HDDManager hm){

        String[] niz=path.split("/");
        int pozicija=niz.length;

        ArrayList<String> listaAdresa=hm.vratiListuAdresa();
        for(String adrese:listaAdresa) {
            String niz2[]=adrese.split("/");
            if(adrese.length()>pozicija) {
                if (niz2[pozicija].equals(obrisaniFolder)) {
                    System.out.println("Obrisi fajl: " + adrese);
                    hm.deleteFromDisk(adrese);
                }

            }

        }




    }



    /*Vracanje na prosli direktorijum*/
    public Directory back(Directory directory){

            if(directory.getParent()==null){
                return directory;
            }else{
                Directory parent=directory.getParent();
                return parent;
            }

    }

    /*Lista direktorijum*/

    public String content(Directory directory) {
        StringBuilder stringbuilder = new StringBuilder();

        stringbuilder.append("Fajlovi:\n");
        for (String filename : directory.getFiles().keySet()) {
            stringbuilder.append(filename).append("\n");
        }

        stringbuilder.append("Folderi:\n");
        for (Directory d : directory.getListDirectory()) {
            stringbuilder.append(d.getName()).append("\n");
        }

        return stringbuilder.toString();
    }

    /*NAPRAVI FOLDER U TRENUTNOM DIREKTORIJUMU*/
    public void createDirectory(String name,Directory parentDir){

        Directory dir=new Directory(name);
        dir.setParent(parentDir);
        parentDir.addSubDirectory(dir);

    }

    /*Obrisi direktorijum*/
    public String removeDirectory(String naziv,Directory parentDir){

        List<Directory> dir=parentDir.getListDirectory();
        for(Directory d:dir){
            if(d.getName().equals(naziv)){
                String nazivObrisanog=d.getName();
                dir.remove(d);
                return nazivObrisanog;
            }
        }
        return "Ne postoji ovaj folder u trenutnom direktorijumu!";
    }

}
