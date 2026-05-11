import cpupaket.CPU;
import fsmpaket.*;
import pmpaket.Process;
import pmpaket.ProcessManager;
import fsmpaket.FileSystemManager;
import mmpaket.MemoryManager;
import hddpaket.HDDManager;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Kernel {

    CPU cpu;
    ProcessManager pm;
    FileSystemManager fsm;
    MemoryManager mm;
    HDDManager hm;
    boolean power;
    Directory currentDirectory;

    KernelLogic kl;
    public Kernel(){



        mm = new MemoryManager();
        pm = new ProcessManager(mm);
        hm = new HDDManager();
        fsm = new FileSystemManager(hm);
        cpu = new CPU(pm,10,fsm,mm);
        currentDirectory=fsm.getRootDirectory();
        kl=new KernelLogic(this);
        power=true;


        // Root
        Directory docs = new Directory("docs");
        Directory media = new Directory("media");
        Directory temp = new Directory("temp");

        fsm.addDirectory("root", docs);
        fsm.addDirectory("root", media);
        fsm.addDirectory("root", temp);

// docs/
        Directory projekti = new Directory("projekti");
        Directory zadaci = new Directory("zadaci");
        fsm.addDirectory("root/docs", projekti);
        fsm.addDirectory("root/docs", zadaci);

        File izvestaj = new File("izvestaj.txt", "Ovo je sadržaj izveštaja.");
        File plan = new File("plan.txt", "Ovo je plan rada.");
        fsm.addFile("root/docs/projekti", izvestaj);
        fsm.addFile("root/docs", plan);

// media/
        Directory slike = new Directory("slike");
        Directory muzika = new Directory("muzika");
        fsm.addDirectory("root/media", slike);
        fsm.addDirectory("root/media", muzika);

        File pesma = new File("pesma.txt", "audio content");
        File fotografija = new File("fotografija.txt", "image content");
        fsm.addFile("root/media/muzika", pesma);
        fsm.addFile("root/media/slike", fotografija);

// temp/
        File tempLog = new File("log.txt", "Temporary logs...");
        fsm.addFile("root/temp", tempLog);




    }

    public void start(){

        String cmd;
        Scanner scan=new Scanner(System.in);
        pm.basicProcesses();

        cpu.start();


        while(power) {


            List<Process> listaProcesa=pm.getProcessesList();


            String trenutniDir=KernelLogic.getPath(currentDirectory);

            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println("C:" + trenutniDir + ">");


            cmd=scan.next();


            /*KOMANDE*/

            if(cmd.equals("cd")){
                String target=scan.next();
                currentDirectory =kl.handleCD(target,currentDirectory);
                continue;
            }
            if(cmd.equals("back")){
                currentDirectory=kl.back(currentDirectory);
                continue;
            }
            if(cmd.equals("dir")){
                String sadrzajFoldera= kl.content(currentDirectory);
                System.out.println(sadrzajFoldera);
                continue;
            }
            if(cmd.equals("mkdir")){
                String naziv=scan.next();
                kl.createDirectory(naziv,currentDirectory);
                continue;
            }
            if(cmd.equals("new")){
                String nazivDatoteke=scan.next();
                String sadrzaj=scan.nextLine();
                fsm.addFile(trenutniDir, new File(nazivDatoteke, sadrzaj));
                continue;

            }
            if(cmd.equals("rm")){
                String naziv=scan.next();

                if(naziv.equals("root")){
                    System.out.println("Ne mozete obrisati root direktorijum!");
                    continue;
                }
                if(naziv.contains(".txt")){
                        System.out.println(fsm.removeFile(trenutniDir,naziv));
                        continue;
                }
                else{
                    String obrisaniFolder=kl.removeDirectory(naziv,currentDirectory);
                    kl.removeOstatak(obrisaniFolder,trenutniDir,hm);
                    continue;
                }
            }
            if(cmd.equals("mem")){
                System.out.println("Ram memorija:");
                System.out.println(pm.vratiZauzetostRama());

            }

            /******************************PROCESI*******************************************/


            if(cmd.equals("ps")){
                pm.addProcessAndAllocate(new Process(10,"ps",75));
                continue;
            }
            if(cmd.equals("read")){
                String naziv=scan.next();
                Process p=new Process(300,"read",50,trenutniDir+"/"+naziv);
                pm.addProcessAndAllocate(p);
            }
            /*ASEMBLER PROCESI*/
            if(cmd.equals("run")){

                String naziv=scan.next();
                String fajlNaDisku="src/asm/" + naziv;


                List<String> instrukcije = ucitajInstrukcijeIzFajla(fajlNaDisku);
                if(instrukcije == null) {
                    System.out.println("Fajl ne postoji ili nije moguće učitati.");
                    continue;
                }
                int burstTime = instrukcije.size();
                Process p = new Process(burstTime, "run", 60, instrukcije);
                pm.addProcessAndAllocate(p);
                continue;
            }

            if(cmd.equals("exit")){
                cpu.iskljuci_procesor();
                power=false;
                break;
            }



        }




    }
    public static List<String> ucitajInstrukcijeIzFajla(String path) {
        List<String> instrukcije = new ArrayList<>();
        try(BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while((line = reader.readLine()) != null) {
                if(!line.trim().isEmpty()) {
                    instrukcije.add(line.trim());
                }
            }
            return instrukcije;
        } catch (IOException e) {
            return null;
        }
    }


}
