import java.util.ArrayList;
import java.util.List;

enum Artifact {
    MAGIC_AXE,      
    MAGIC_BOAT,     
    CLIMBING_GEAR,  
    WINGS           
}

interface TrialScenario {
  String getScenarioName();
  boolean executeTrial(List<Artifact> artifacts);
}

class ForestScenario implements TrialScenario {
  @Override public String getScenarioName() { return "Густі хащі Темного лісу"; }
  
  @Override public boolean executeTrial(List<Artifact> artifacts) {
      return artifacts.contains(Artifact.MAGIC_AXE) || artifacts.contains(Artifact.WINGS);
  }
}

class RiverScenario implements TrialScenario {
  @Override public String getScenarioName() { return "Бурхлива глибока річка"; }
  
  @Override public boolean executeTrial(List<Artifact> artifacts) {
      return artifacts.contains(Artifact.MAGIC_BOAT) || artifacts.contains(Artifact.WINGS);
  }
}

class MountainScenario implements TrialScenario {
  @Override public String getScenarioName() { return "Небезпечні скелясті гори"; }
  
  @Override public boolean executeTrial(List<Artifact> artifacts) {
      return artifacts.contains(Artifact.CLIMBING_GEAR) || artifacts.contains(Artifact.WINGS);
  }
}

class ForestAndRiverScenario implements TrialScenario {
  @Override public String getScenarioName() { return "Затоплений ліс (Ліс + Річка)"; }
  
  @Override public boolean executeTrial(List<Artifact> artifacts) {
      boolean hasAxe = artifacts.contains(Artifact.MAGIC_AXE);
      boolean hasBoat = artifacts.contains(Artifact.MAGIC_BOAT);
      boolean hasWings = artifacts.contains(Artifact.WINGS);
      
      return hasWings || (hasAxe && hasBoat);
  }
}

class Unit {
  private String name;
  private List<Artifact> inventory;
  private TrialScenario currentScenario;

  public Unit(String name) {
      this.name = name;
      this.inventory = new ArrayList<>();
  }

  public void addArtifact(Artifact artifact) {
      if (inventory.size() < 2) {
          inventory.add(artifact);
          System.out.println(name + " бере артефакт: " + artifact);
      } else {
          System.out.println("Інвентар " + name + " повний! Можна мати лише 2 артефакти.");
      }
  }

  public void setScenario(TrialScenario scenario) {
      this.currentScenario = scenario;
  }

  public void playScenario() {
      if (currentScenario == null) {
          System.out.println(name + " не має обраного сценарію!");
          return;
      }

      System.out.println("\n" + name + " починає сценарій: [" + currentScenario.getScenarioName() + "]");
      
      // Делегуємо перевірку стратегії
      boolean isSuccess = currentScenario.executeTrial(inventory);

      if (isSuccess) {
          System.out.println("УСПІХ! " + name + " успішно проходить випробування завдяки своїм артефактам.");
      } else {
          System.out.println("ПОРАЗКА! " + name + " не має потрібних артефактів і гине в темряві.");
      }
  }
}

public class project10 {
  public static void main(String[] args) {
      System.out.println("=== ГРА: ТЕМНИЙ ЛІС ===");

      Unit elf = new Unit("Ельф-розвідник");
      Unit dwarf = new Unit("Гном-воїн");
      Unit mage = new Unit("Маг-універсал");

      elf.addArtifact(Artifact.MAGIC_AXE);
      elf.addArtifact(Artifact.MAGIC_BOAT);

      dwarf.addArtifact(Artifact.CLIMBING_GEAR);
      dwarf.addArtifact(Artifact.MAGIC_AXE);
      dwarf.addArtifact(Artifact.MAGIC_BOAT); 

      mage.addArtifact(Artifact.WINGS); 

      TrialScenario mountainTrial = new MountainScenario();
      TrialScenario comboTrial = new ForestAndRiverScenario();
      TrialScenario riverTrial = new RiverScenario();

      
      dwarf.setScenario(mountainTrial);
      dwarf.playScenario(); 
      
      elf.setScenario(comboTrial);
      elf.playScenario();

      
      dwarf.setScenario(riverTrial);
      dwarf.playScenario();
      
      mage.setScenario(comboTrial);
      mage.playScenario();
  }
}