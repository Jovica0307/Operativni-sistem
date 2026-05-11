package pmpaket;

import mmpaket.MemoryBlock;
import mmpaket.MemoryManager;

import java.util.*;

public class ProcessManager implements Scheduler{
    private List<Process> processesList;

    private MemoryManager mm;
    public ProcessManager(MemoryManager mm){

        processesList=new ArrayList<>();
        this.mm=mm;

    }
    public void basicProcesses(){

        addProcessAndAllocate(new Process(400,"11", 10));
        addProcessAndAllocate(new Process(500,"stalni",100));
        addProcessAndAllocate(new Process(500,"stalni",55));
        addProcessAndAllocate(new Process(500,"stalni",50));
        addProcessAndAllocate(new Process(200,"4",10));
        addProcessAndAllocate(new Process(100,"5",10));
        addProcessAndAllocate(new Process(200,"6",60));
        addProcessAndAllocate(new Process(99,"7",10));
        addProcessAndAllocate(new Process(90,"8",70));
        addProcessAndAllocate(new Process(50,"9",10));
        addProcessAndAllocate(new Process(80,"10",10));





    }

    /*SPN BEZ PREKIDANJA*/
    public Process nextProcess() {

        if(processesList.isEmpty())
            return null;
        Process shortest=processesList.get(0);
        for(Process p:processesList){

            if(p.getBurstTime()<shortest.getBurstTime()) {
                shortest = p;
            }
        }
        if(shortest.getCode().equals("run")){
            shortest.setState(ProcessState.RUNNING);
            return shortest;
        }

        if(shortest.getCode().equals("stalni")){
            shortest.setState(ProcessState.RUNNING);
            return shortest;
        }
        processesList.remove(shortest);
        shortest.setState(ProcessState.RUNNING);
        return shortest;

    }

    /*DODAJE PROCES I ZAUZIMA POTREBNU MEMORIJU NA RAMU*/
    public void addProcessAndAllocate(Process p){
        p.setState(ProcessState.READY);
        System.out.println("Proces: " + p.getCode() + " dodan!" + " bursttime:" + p.getBurstTime());
        mm.allocateMemory(p);
        processesList.add(p);

    }
    /* VRACA ZAUZETU RAM MEMORIJU NA OSNOVU LISTE PROCESA I LISTE BLOKOVA IZ RAMA */
    public String vratiZauzetostRama() {
        StringBuilder ispis = new StringBuilder();

        double zbir=0;
        for (Process p : processesList) {

            Map<Integer, Integer> procesMapa = p.getPageTable();

            if (procesMapa.isEmpty()) {
                continue; // preskoci procese koji nemaju zauzet RAM
            }

            ispis.append("Proces ").append(p.getCode()).append(" zauzima blokove na adresama: ");

            for (Integer fizickaAdresa : procesMapa.values()) {
                zbir+=20;
                ispis.append(fizickaAdresa).append(" ");
            }

            ispis.append("\n");
        }
        float opterecenost=((float)zbir/1000)*100;
        ispis.append("\n");
        ispis.append("Opterecenost rama:" + opterecenost + "%");


        return ispis.toString();
    }


    public void addProcess(Process p){
        p.setState(ProcessState.READY);
        processesList.add(p);
    }
    public void obrisiProcese(){
        processesList.clear();
    }


    public List<Process> getProcessesList() {
        return processesList;
    }

    public void setProcessesList(List<Process> processesList) {
        this.processesList = processesList;
    }

    public void removeProcess(Process p){
        processesList.remove(p);
    }

    public String toString() {
        String result = "";
        for (Process p: processesList) {
            result += p + "\n";
        }
        return result;
    }
    public boolean isEmpty(){
        if(processesList.isEmpty())
            return true;
        return false;
    }


}
