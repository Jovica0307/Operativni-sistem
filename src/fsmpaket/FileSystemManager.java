package fsmpaket;

import hddpaket.HDD;
import hddpaket.HDDManager;

public class FileSystemManager {

    Directory rootDirectory;
    HDDManager hm;
    public FileSystemManager(HDDManager hm)
    {
        this.rootDirectory = new Directory("root");
        this.hm=hm;
    }

    public Directory navigateToDirectory(String path){

        String[] parts=path.split("/");
        Directory current=rootDirectory;


        for(int i=1;i<parts.length;i++){
            current=current.getSubDirectory(parts[i]);
            if(current==null){
                throw new RuntimeException("Directory not found:" + parts[i]);
            }

        }

        return current;
    }

    /*Brise fajl iz odredjenog direktorijuma*/

    public String removeFile(String path,String name){

            Directory targetDir=navigateToDirectory(path);

            String address=path + "/" + name;

            for(String filename:targetDir.getFiles().keySet()){
                if(filename.equals(name)){
                    hm.deleteFromDisk(address);
                    targetDir.getFiles().remove(filename);
                    return "Fajl je obrisan!";
                }

            }
            return "Ne postoji ovaj fajl u direktorijumu!";

    }



    /*Dodaje fajl u odredjeni direktorijum*/
    /*Dodavanje kontenta fajla u memoriju pomocu hddManagera*/
    public void addFile(String path, File file) {
        Directory targetDir = navigateToDirectory(path);

        String address=path + "/" + file.getName();

        System.out.println(address);

        hm.writeToDisk(address, file.getContent());

        targetDir.addFile(file);

    }

    /*CITA SADRZAJ SA FAJLA POZIVOM HM.READFROM DISK I SLANJEM ADRESE GDJE SE NALAZI FAJL*/
    public String readFile(String path){


        String[] parts=path.split("/");
        String fileName=parts[parts.length-1];

        /*PRAVI PUTANJU DO DIREKTORIJUMA DA VIDIMO POSTOJI LI FAJL SA OVIM IMENOM U TOM DIREKTORIJUMU*/
        String dirPath = String.join("/", java.util.Arrays.copyOf(parts, parts.length - 1));
        Directory targetDir=navigateToDirectory(dirPath);

        if(!targetDir.getFiles().containsKey(fileName)){
            return "Fajl se ne nalazi u ovom direktorijumu!";
        }

        return hm.readFromDisk(path);

    }

    /*Dodaje direktorijum u odredjeni direktorijum*/

    public void addDirectory(String path,Directory d){

        Directory parentDir=navigateToDirectory(path);
        d.setParent(parentDir);
        parentDir.addSubDirectory(d);

    }


    public Directory getRootDirectory() {
        return rootDirectory;
    }
}
