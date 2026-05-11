package cpupaket;
import mmpaket.MemoryManager;
import pmpaket.*;
import pmpaket.Process;
import fsmpaket.*;

import java.util.List;

public class CPU extends Thread{

    MemoryManager mm;
    FileSystemManager fsm;
    private ProcessManager pm;
    private float quantum;

    private int IP = 0;
    private int SP = 0;
    private int R1 = 0;
    private int R2 = 0;
    private int R3 = 0;
    private int R4 = 0;

    public CPU(ProcessManager pm, float quantum, FileSystemManager fsm, MemoryManager mm){
        this.pm=pm;
        this.quantum=quantum;
        this.fsm=fsm;
        this.mm=mm;
    }



    public void run(){

            while(!pm.isEmpty()){

                Process p=pm.nextProcess();

                if(p.getCode().equals("stalni")){
                    continue;
                }
                if(p.getCode().equals("run")){

                    executeAsmCode(p);

                    continue;
                }
                if(p.getCode().equals("ps")){
                    System.out.println(pm);
                }else {
                    p.setRemainingTime(p.getRemainingTime() + 9);
                }
                if(p.getCode().equals("read")){
                    if(p.getRemainingTime()<=quantum)
                        System.out.println(fsm.readFile(p.getPutanja()));
                }

                try {
                    Thread.sleep((long)quantum);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                p.setRemainingTime(p.getRemainingTime() - quantum);


                if (p.getRemainingTime()>0) {
                    pm.addProcess(p);
                }else{
                    mm.freeMemory(p);
                }


            }


    }
    public void vratiVrednosti(){
        IP=0;
        R1=0;
        R2=0;
        R3=0;
        R4=0;
    }

    private int getRegister(String reg) {
        switch (reg) {
            case "R1": return R1;
            case "R2": return R2;
            case "R3": return R3;
            case "R4": return R4;
            default: return 0;
        }
    }

    private void setRegister(String reg, int value) {
        switch (reg) {
            case "R1": R1 = value; break;
            case "R2": R2 = value; break;
            case "R3": R3 = value; break;
            case "R4": R4 = value; break;
        }
    }

    private void executeAsmCode(Process p) {
        List<String> instructions = p.getInstructions();
        System.out.println(instructions);
        int instructionCount = instructions.size();
        int timeUsed = 0;
        IP=0;


        while (IP != Integer.MAX_VALUE && IP < instructionCount && timeUsed < quantum) {
            String instr = instructions.get(IP);
            interpret(instr);
            if(IP!=Integer.MAX_VALUE) {
                IP++;
            }
            timeUsed++;
        }

        pm.removeProcess(p);/*STAVILI SMO DA GA OBRISE*/
        mm.freeMemory(p);
    }


    private void interpret(String instr) {
        String[] parts = instr.trim().split("\\s+|,\\s*");
        String cmd = parts[0];

        switch (cmd) {
            case "LOAD":
                setRegister(parts[1], Integer.parseInt(parts[2]));
                break;

            case "ADD":
                setRegister(parts[1], getRegister(parts[1]) + getRegister(parts[2]));
                break;

            case "SUB":
                setRegister(parts[1], getRegister(parts[1]) - getRegister(parts[2]));
                break;

            case "MUL":
                setRegister(parts[1], getRegister(parts[1]) * getRegister(parts[2]));
                break;

            case "DIV":
                int divisor = getRegister(parts[2]);
                if (divisor != 0)
                    setRegister(parts[1], getRegister(parts[1]) / divisor);
                else
                    System.out.println("Greška: Deljenje sa nulom!");
                break;

            case "MOV":
                setRegister(parts[1], getRegister(parts[2]));
                break;

            case "INC":
                setRegister(parts[1], getRegister(parts[1]) + 1);
                break;

            case "DEC":
                setRegister(parts[1], getRegister(parts[1]) - 1);
                break;

            case "PRINT":
                System.out.println(parts[1] + " = " + getRegister(parts[1]));
                break;

            case "END":
                IP = Integer.MAX_VALUE;
                break;

            default:
                System.out.println("Nepoznata instrukcija: " + instr);
        }
    }

    public void iskljuci_procesor(){
        pm.obrisiProcese();
    }



}
