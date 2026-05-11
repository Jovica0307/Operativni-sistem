package pmpaket;

import java.util.HashMap;
import java.util.List;

public class Process {


    private HashMap<Integer,Integer> pageTable= new HashMap();
    public static volatile int counter=0;
    private int id;
    ProcessState state;
    private String code;
    private String putanja;
    private float burstTime;
    private float remainingTime;

    private List<String> instrukcije;

    int memorySize;

    public Process(float burstTime, String code, int memorySize, List<String> instrukcije) {
        this.id = counter++;
        this.burstTime = burstTime;
        this.remainingTime = burstTime;
        this.code = code;
        this.state = ProcessState.NEW;
        this.memorySize = memorySize;
        this.instrukcije = instrukcije;
    }



    public Process(float burstTime,String code,int memorySize) {
        this.id=counter++;
        this.burstTime=burstTime;
        this.code = code;
        this.remainingTime=burstTime;
        this.state=ProcessState.NEW;
        this.memorySize=memorySize;
    }

    public Process(float burstTime,String code,int memorySize,String putanja) {
        this.id=counter++;
        this.burstTime=burstTime;
        this.code = code;
        this.remainingTime=burstTime;
        this.state=ProcessState.NEW;
        this.memorySize=memorySize;
        this.putanja=putanja;
    }


    /*MAPIRANJE*/

    public void addPageMapping(int pageNumber,int frameAddress){

        pageTable.put(pageNumber,frameAddress);

    }
    public HashMap<Integer,Integer> getPageTable(){
        return pageTable;
    }
    public String getPutanja() {
        return putanja;
    }


    public void start() {
        this.state = ProcessState.RUNNING;
        System.out.println("Process " + id + " started.");

    }

    public void terminate() {
        this.state = ProcessState.TERMINATED;
        System.out.println("Process " + id + " terminated.");
    }

    public void block() {
        this.state = ProcessState.BLOCKED;
        System.out.println("Process " + id + " is blocked.");
    }

    public void unblock() {
        this.state = ProcessState.READY;
        System.out.println("Process " + id + " is unblocked.");
    }




    /*GETERI I SETERI*/

    public List<String> getInstructions() {
        return instrukcije;
    }

    public void setInstructions(List<String> instrukcije) {
        this.instrukcije = instrukcije;
    }

    public int getMemorySize() {
        return memorySize;
    }

    public void setMemorySize(int memorySize) {
        this.memorySize = memorySize;
    }

    @Override
    public String toString() {
        return "Proces " + code + " preostalo: " + remainingTime;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ProcessState getState() {
        return state;
    }

    public void setState(ProcessState state) {
        this.state = state;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public float getBurstTime() {
        return burstTime;
    }

    public void setBurstTime(float burstTime) {
        this.burstTime = burstTime;
    }

    public float getRemainingTime() {
        return remainingTime;
    }

    public void setRemainingTime(float remainingTime) {
        this.remainingTime = remainingTime;
    }
}
