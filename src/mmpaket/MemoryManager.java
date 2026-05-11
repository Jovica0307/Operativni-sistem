    package mmpaket;
    import pmpaket.*;
    import pmpaket.Process;
    import java.util.ArrayList;
    import java.util.Map;

    public class MemoryManager {

        RAM ram;

        public MemoryManager(){

            ram=new RAM(1000,20);

        }

        /*VRACA ZAUZETOST RAMA*/
        public ArrayList<MemoryBlock> zauzeceMemorije(){

            return ram.getMemory();


        }

        public void allocateMemory(Process p){

            int memoryNeeded=p.getMemorySize();
            int requiredPages = (int) Math.ceil((double) memoryNeeded / 20);

            ArrayList<MemoryBlock> slobodni_blokovi=foundFreeSpace(requiredPages);

            if (slobodni_blokovi == null) {
                System.out.println("Nema dovoljno slobodne memorije za proces " + p.getId());
                return;
            }
            int k=0;
            for(MemoryBlock mb:slobodni_blokovi){
                mb.setAllocated(true);
                p.addPageMapping(k,slobodni_blokovi.get(k).getAddress());
                k+=1;
            }

        }

        public void freeMemory(Process p){

            Map<Integer,Integer> mapa_blokova=p.getPageTable();
            ArrayList<MemoryBlock> lista_blokova=ram.getMemory();

            for(int adresa:mapa_blokova.values()){
                for(MemoryBlock blok:lista_blokova){
                    if(blok.getAddress()==adresa){
                        blok.setAllocated(false);
                        break;
                    }
                }

            }
            p.getPageTable().clear();

        }

        /*PRONALAZI SLOBODNU MEMORIJU NA RAMU*/
        public ArrayList<MemoryBlock> foundFreeSpace(int size) {
            ArrayList<MemoryBlock> freeBlocks = new ArrayList<>();

            for (MemoryBlock block : ram.getMemory()) {
                if (!block.isAllocated()) {
                    freeBlocks.add(block);
                    if (freeBlocks.size() == size) {
                        return freeBlocks;
                    }
                }
            }

            // Ako nema dovoljno slobodnog prostora
            return null;
        }


        public void getProcessMemoryAddress(Process p) {
            System.out.println("Proces " + p.getId() + " koristi sledeće RAM adrese:");
            for (Map.Entry<Integer, Integer> entry : p.getPageTable().entrySet()) {
                System.out.println("Virtuelna stranica " + entry.getKey() + " → Fizička adresa " + entry.getValue());
            }
        }

    }
