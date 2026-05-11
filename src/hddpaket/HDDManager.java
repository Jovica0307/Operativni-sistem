package hddpaket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HDDManager {

    private Map<String,Block> fileTable;
    private HDD hdd;

    public HDDManager(){
        hdd=new HDD();
        fileTable=new HashMap<>();
    }


    public boolean writeToDisk(String address,String data){

        int dataLength=data.length()*2;
        int blockSize=Block.blockSize;
        int blocksNeeded = (int) Math.ceil((double) dataLength / blockSize);

        System.out.println(dataLength);
        System.out.println(blocksNeeded);

        /*Trazenje slobodnih blokova*/
        List<Block> freeBlocks=new ArrayList<>();
        for(Block b:hdd.getBlockList()){
            if(b.isFree()){
                freeBlocks.add(b);
                if(freeBlocks.size()==blocksNeeded)break;
            }
        }

        if(freeBlocks.size()<blocksNeeded)
            return false;


        /*Stavljanje kontenta i ulancavanje*/
        Block trenutni=null;
        for(int i=0;i<blocksNeeded;i++){
            int start= i * (Block.blockSize/2);
            int end=Math.min(start + (Block.blockSize/2),data.length());


            trenutni=freeBlocks.get(i);
            trenutni.setFree(false);
            if(i==0){
                fileTable.put(address,trenutni);
            }

            trenutni.setContent(data.substring(start,end));

            if(i<blocksNeeded-1){
                trenutni.setNext(freeBlocks.get(i+1));
            }
            System.out.println("Na blok sa adresom:" + trenutni.getAddress() + " je postavljen string:" + data.substring(start,end));
        }

        return true;
    }
    public void deleteFromDisk(String address){


        Block pocetni=null;
        for(String adrese:fileTable.keySet()){
            if(address.equals(adrese)) {
                pocetni=fileTable.get(adrese);
                break;
            }
        }
        while(pocetni!=null) {
            pocetni.setFree(true);
            pocetni.setContent("");
            pocetni = pocetni.getNext();
        }
        fileTable.remove(address);
    }

    public String readFromDisk(String address){

        StringBuilder content=new StringBuilder();
        if(fileTable.containsKey(address)){
            Block trenutni=fileTable.get(address);
            while(trenutni!=null){

                content.append(trenutni.getContent());
                trenutni=trenutni.getNext();
            }
        }else{

            System.out.println("Fajl se ne nalazi na disku");
        }

        return content.toString();

    }
    public boolean isDataInDisk(String address){

        if(fileTable.containsKey(address))
            return true;

        return false;

    }

    public Map<String, Block> getFileTable() {
        return fileTable;
    }

    public HDD getHdd() {
        return hdd;
    }
    public ArrayList<String> vratiListuAdresa(){

        ArrayList<String> listaAdresa=new ArrayList<>();
        for(String adresa:fileTable.keySet()){
            listaAdresa.add(adresa);
        }
        return listaAdresa;
    }

}
