   package mars.mips.instructions.customlangs;
    import mars.simulator.*;
    import mars.mips.hardware.*;
    import mars.mips.instructions.syscalls.*;
    import mars.*;
    import mars.util.*;
    import java.util.*;
    import java.io.*;
    import mars.mips.instructions.*;
    import java.util.Random;

public class SmashBrosAssembly extends CustomAssembly {
    @Override
    public String getName(){
        return "Super Smash Bros. Assembly";
    }

    @Override
    public String getDescription(){
        return "Smash based assembly language that can simulate a fight";
    }

    @Override
    protected void populate(){
        instructionList.add(
                new BasicInstruction("chf $t1,-100",
            	 "Choose fighter : Load the specified value into the specified register",
                BasicInstructionFormat.I_FORMAT,
                "000001 fffff 00000 ssssssssssssssss",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     //int add1 = RegisterFile.getValue(operands[0]);
                     int add2 = operands[1] << 16 >> 16;
                     //int sum = add1 + add2;
                     RegisterFile.updateRegister(operands[0], add2);
                  }
               }));
        instructionList.add(
                new BasicInstruction("cycl label",
            	 "Cyclone : Cyclone (jump) to the specified label",
                BasicInstructionFormat.J_FORMAT,
                "000011 ffffffffffffffffffffffffff",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     Globals.instructionSet.processJump(
                        ((RegisterFile.getProgramCounter() & 0xF0000000)
                                | (operands[0] << 2)));
                  }
               }));
        instructionList.add(
                new BasicInstruction("tmu $t0, $t1, $t2",
            	 "Team Up: add the values of $t1 and $t2 and store it in $t0",
                BasicInstructionFormat.R_FORMAT,
                "001000 fffff sssss ttttt 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int add1 = RegisterFile.getValue(operands[1]);
                     int add2 = RegisterFile.getValue(operands[2]);
                     int sum = add1 + add2;
                  // overflow on A+B detected when A and B have same sign and A+B has other sign.
                     if ((add1 >= 0 && add2 >= 0 && sum < 0)
                        || (add1 < 0 && add2 < 0 && sum >= 0))
                     {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                     }
                     RegisterFile.updateRegister(operands[0], sum);
                  }
               }));
        instructionList.add(
                new BasicInstruction("fta $t0, $t1, $t2",
            	 "Fight Against: subtract the values of $t1 and $t2 and store it in $t0",
                BasicInstructionFormat.R_FORMAT,
                "001000 fffff sssss ttttt 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int sub1 = RegisterFile.getValue(operands[1]);
                     int sub2 = RegisterFile.getValue(operands[2]);
                     int dif = sub1 - sub2;
                  // overflow on A-B detected when A and B have opposite signs and A-B has B's sign
                     if ((sub1 >= 0 && sub2 < 0 && dif < 0)
                        || (sub1 < 0 && sub2 >= 0 && dif >= 0))
                     {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                     }
                     RegisterFile.updateRegister(operands[0], dif);
                  }
               }));
        instructionList.add(
                new BasicInstruction("cmbo $t0, $t1, $t2",
            	 "Combo: multiply the values of $t1 and $t2 and store it in $t0",
                BasicInstructionFormat.R_FORMAT,
                "001111 fffff sssss ttttt 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int mult1 = RegisterFile.getValue(operands[1]);
                     int mult2 = RegisterFile.getValue(operands[2]);
                     int prod = mult1 * mult2;
                  // overflow on A-B detected when A and B have opposite signs and A-B has B's sign
                     /*if ((sub1 >= 0 && sub2 < 0 && dif < 0)
                        || (sub1 < 0 && sub2 >= 0 && dif >= 0))
                     {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                     }*/
                     RegisterFile.updateRegister(operands[0], prod);
                  }
               }));
        instructionList.add(
                new BasicInstruction("mfair $t0, $t1, $t2",
            	 "Marth Forward Air: divide the values of $t1 and $t2 and store it in $t0 (int division)",
                BasicInstructionFormat.R_FORMAT,
                "011111 fffff sssss ttttt 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int div1 = RegisterFile.getValue(operands[1]);
                     int div2 = RegisterFile.getValue(operands[2]);
                     int quo = div1 / div2;
                  // overflow on A-B detected when A and B have opposite signs and A-B has B's sign
                     /*if ((sub1 >= 0 && sub2 < 0 && dif < 0)
                        || (sub1 < 0 && sub2 >= 0 && dif >= 0))
                     {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                     }*/
                     RegisterFile.updateRegister(operands[0], quo);
                  }
               }));
        instructionList.add(
                new BasicInstruction("cwn $t0, $t1, label",
            	 "Change Wind North: Jump to the specified label if $t0 is greater than $t1",
                BasicInstructionFormat.I_BRANCH_FORMAT,
                "111111 fffff sssss tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int val1 = RegisterFile.getValue(operands[0]);
                     int val2 = RegisterFile.getValue(operands[1]);
                  // overflow on A-B detected when A and B have opposite signs and A-B has B's sign
                     /*if ((sub1 >= 0 && sub2 < 0 && dif < 0)
                        || (sub1 < 0 && sub2 >= 0 && dif >= 0))
                     {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                     }*/
                     if(val1 > val2){
                        Globals.instructionSet.processBranch(operands[2]);
                     }
                  }
               }));
        instructionList.add(
                new BasicInstruction("cws $t0, $t1, label",
            	 "Change Wind South: Jump to the specified label if $t0 is less than $t1",
                BasicInstructionFormat.I_BRANCH_FORMAT,
                "111101 fffff sssss tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int val1 = RegisterFile.getValue(operands[0]);
                     int val2 = RegisterFile.getValue(operands[1]);
                     
                  // overflow on A-B detected when A and B have opposite signs and A-B has B's sign
                     /*if ((sub1 >= 0 && sub2 < 0 && dif < 0)
                        || (sub1 < 0 && sub2 >= 0 && dif >= 0))
                     {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                     }*/
                     if(val1 < val2){
                        Globals.instructionSet.processBranch(operands[2]);
                     }
                  }
               }));
        instructionList.add(
                new BasicInstruction("cww $t0, $t1, label",
            	 "Change Wind West: Jump to the specified label if $t0 is equal to $t1",
                BasicInstructionFormat.I_BRANCH_FORMAT,
                "111101 fffff sssss tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int val1 = RegisterFile.getValue(operands[0]);
                     int val2 = RegisterFile.getValue(operands[1]);
                     
                  // overflow on A-B detected when A and B have opposite signs and A-B has B's sign
                     /*if ((sub1 >= 0 && sub2 < 0 && dif < 0)
                        || (sub1 < 0 && sub2 >= 0 && dif >= 0))
                     {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                     }*/
                     if(val1 == val2){
                        Globals.instructionSet.processBranch(operands[2]);
                     }
                  }
               }));
        instructionList.add(
                new BasicInstruction("cwe $t0, $t1, label",
            	 "Change Wind East: Jump to the specified label if $t0 does not equal $t1",
                BasicInstructionFormat.I_BRANCH_FORMAT,
                "111101 fffff sssss tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int val1 = RegisterFile.getValue(operands[0]);
                     int val2 = RegisterFile.getValue(operands[1]);
                     
                  // overflow on A-B detected when A and B have opposite signs and A-B has B's sign
                     /*if ((sub1 >= 0 && sub2 < 0 && dif < 0)
                        || (sub1 < 0 && sub2 >= 0 && dif >= 0))
                     {
                        throw new ProcessingException(statement,
                            "arithmetic overflow",Exceptions.ARITHMETIC_OVERFLOW_EXCEPTION);
                     }*/
                     if(val1 != val2){
                        Globals.instructionSet.processBranch(operands[2]);
                     }
                  }
               }));
         instructionList.add(
                new BasicInstruction("ko $t0",
            	 "Knocked Out: Sets the value of the specified register to 0",
                BasicInstructionFormat.R_FORMAT,
                "100000 fffff 00000 00000 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     RegisterFile.updateRegister(operands[0], 0);
                  }
               }));
         instructionList.add(
                new BasicInstruction("ss $t0, $t1, 100",
            	 "Steal Stock: Subtracts the specified value from $t0 and adds it to $t1",
                BasicInstructionFormat.I_FORMAT,
                "010000 fffff sssss tttttttttttttttt",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int reg1 = RegisterFile.getValue(operands[0]);
                     int reg2 = RegisterFile.getValue(operands[1]);
                     int val = operands[2] << 16 >> 16;
                     int newReg1 = reg1 - val;
                     int newReg2 = reg2 + val;
                     RegisterFile.updateRegister(operands[0], newReg1);
                     RegisterFile.updateRegister(operands[1], newReg2);
                  }
               }));
         instructionList.add(
                new BasicInstruction("rft $t0",
            	 "Reflect: Reflects the value onto itself, essentially halfing its value",
                BasicInstructionFormat.R_FORMAT,
                "100001 fffff 00000 00000 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int reg1 = RegisterFile.getValue(operands[0]);
                     int newReg = reg1/2;
                     RegisterFile.updateRegister(operands[0], newReg);
                     
                  }
               }));
         instructionList.add(
                new BasicInstruction("shd $t0, $t1",
            	 "Shield: Finds the minimum value of the two registers, and subtracts it from both registers",
                BasicInstructionFormat.R_FORMAT,
                "011000 fffff sssss 00000 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int reg1 = RegisterFile.getValue(operands[0]);
                     int reg2 = RegisterFile.getValue(operands[1]);
                     int min = Math.min(reg1, reg2);
                     int newReg1 = reg1 - min;
                     int newReg2 = reg2 - min;
                     RegisterFile.updateRegister(operands[0], newReg1);
                     RegisterFile.updateRegister(operands[1], newReg2);
                     
                  }
               }));
         instructionList.add(
                new BasicInstruction("abs $t0, $t1",
            	 "Absorb: Finds the minimum value of the two registers, and adds it to both registers",
                BasicInstructionFormat.R_FORMAT,
                "110000 fffff sssss 00000 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int reg1 = RegisterFile.getValue(operands[0]);
                     int reg2 = RegisterFile.getValue(operands[1]);
                     int min = Math.min(reg1, reg2);
                     int newReg1 = reg1 + min;
                     int newReg2 = reg2 + min;
                     RegisterFile.updateRegister(operands[0], newReg1);
                     RegisterFile.updateRegister(operands[1], newReg2);
                     
                  }
               }));
         instructionList.add(
                new BasicInstruction("sfg $t0",
            	 "Special Flag: Increments the specified register by 1",
                BasicInstructionFormat.R_FORMAT,
                "001100 fffff 00000 00000 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int reg1 = RegisterFile.getValue(operands[0]);
                     int newReg1 = reg1 + 1;
                     RegisterFile.updateRegister(operands[0], newReg1);
                     
                     
                  }
               }));
         instructionList.add(
                new BasicInstruction("wnr $t0, $t1, $t3",
            	 "Winner: Compares the values of $t1 and $t3 and stores the max in $t0",
                BasicInstructionFormat.R_FORMAT,
                "101010 fffff sssss ttttt 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int reg1 = RegisterFile.getValue(operands[1]);
                     int reg2 = RegisterFile.getValue(operands[2]);
                     int maxReg = Math.max(reg1, reg2);
                     RegisterFile.updateRegister(operands[0], maxReg);
                  }
               }));
         instructionList.add(
                new BasicInstruction("lsr $t0, $t1, $t3",
            	 "Loser: Compares the values of $t1 and $t3 and stores the min in $t0",
                BasicInstructionFormat.R_FORMAT,
                "010101 fffff sssss ttttt 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     int reg1 = RegisterFile.getValue(operands[1]);
                     int reg2 = RegisterFile.getValue(operands[2]);
                     int minReg = Math.min(reg1, reg2);
                     RegisterFile.updateRegister(operands[0], minReg);
                  }
               }));
         instructionList.add(
                new BasicInstruction("nocontest",
            	 "No contest: Sets all registers to 0",
                BasicInstructionFormat.R_FORMAT,
                "000111 00000000000000000000000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     for(int i = 8; i < 16; i++){
                        RegisterFile.updateRegister(i, 0);
                     }
                  }
               }));
         instructionList.add(
                new BasicInstruction("at $t0",
            	 "Summons a character from 1-10 and adds it to the register",
                BasicInstructionFormat.R_FORMAT,
                "000010 fffff 00000 00000 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     Random random = new Random();
                     int val = random.nextInt(10) + 1;
                     int reg = RegisterFile.getValue(operands[0]);
                     switch(val){
                        case 1:
                           SystemIO.printString("You got Bomberman! He added " + val + " to your score!\n");
                           RegisterFile.updateRegister(operands[0], reg+val);
                           break;
                        case 2:
                           SystemIO.printString("You got Shovel Knight! He added " + val + " to your score!\n");
                           RegisterFile.updateRegister(operands[0], reg+val);
                           break;
                        case 3:
                           SystemIO.printString("You got Midna! She added " + val + " to your score!\n");
                           RegisterFile.updateRegister(operands[0], reg+val);
                           break;
                        case 4:
                           SystemIO.printString("You got Skull Kid! He added " + val + " to your score!\n");
                           RegisterFile.updateRegister(operands[0], reg+val);
                           break;
                        case 5:
                           SystemIO.printString("You got Chain Chomp! He added " + val + " to your score!\n");
                           RegisterFile.updateRegister(operands[0], reg+val);
                           break;
                        case 6:
                           SystemIO.printString("You got Ghirahim! He added " + val + " to your score!\n");
                           RegisterFile.updateRegister(operands[0], reg+val);
                           break;
                        case 7:
                           SystemIO.printString("You got Knuckles! He added " + val + " to your score!\n");
                           RegisterFile.updateRegister(operands[0], reg+val);
                           break;
                        case 8:
                           SystemIO.printString("You got Hammer Bro! He added " + val + " to your score!\n");
                           RegisterFile.updateRegister(operands[0], reg+val);
                           break;
                        case 9:
                           SystemIO.printString("You got Shadow! He added " + val + " to your score!\n");
                           RegisterFile.updateRegister(operands[0], reg+val);
                           break;
                        case 10:
                           SystemIO.printString("You got Waluigi! He added " + val + " to your score!\n");
                           RegisterFile.updateRegister(operands[0], reg+val);
                           break;
                        default:
                           SystemIO.printString("You didn't get a character\n");
                     }
                     
                  }
               }));
         instructionList.add(
                new BasicInstruction("pkmn $t0",
            	 "Pokemon: Summons a pokemon and adds the value to the register",
                BasicInstructionFormat.R_FORMAT,
                "110111 fffff 00000 00000 00000 000000",
                new SimulationCode()
               {
                   public void simulate(ProgramStatement statement) throws ProcessingException
                  {
                     int[] operands = statement.getOperands();
                     Random random = new Random();
                     int val = random.nextInt(10) + 1;
                     int reg = RegisterFile.getValue(operands[0]);
                     if(val < 10){
                        SystemIO.printString("You got caterpie! He added 1 to your score!\n");
                        RegisterFile.updateRegister(operands[0], reg + 1);
                     }
                     else{
                        SystemIO.printString("You got Arceus! He added 100 to your score!\n");
                        RegisterFile.updateRegister(operands[0], reg + 100);
                     }
                  }
               }));
    }
}
