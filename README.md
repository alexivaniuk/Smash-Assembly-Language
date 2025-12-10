# Smash-Assembly-Language
Introduction: My assembly language is based on the fighting game Super Smash Bros. The language’s instructions take inspiration from the game’s mechanics, including different items and game modes. It also takes inspiration from some of the franchises represented in Smash, including the Legend of Zelda and Pokemon.

Instructions Implemented:
- chf: similar to li, loads a specified value into the specified register
- cycl: similar to jump, you cyclone to a specified label
- tmu: similar to add, adds the values of ssb1 and ssb2 and stores it in ssb0
- fta: similar to sub, subtracts the values of ssb1 and ssb2 and stores it in ssb0
- cmbo: similar to mult, multiplies the values of ssb1 and ssb2 and stores it in ssb0
- mfair: similar to div, divides the values of ssb1 and ssb2 and stores it in ssb0
- cwn: similar to bgt, branches if ssb1, is greater than ssb2.
- cws: similar to blt, branches if ssb1, is less than ssb2.
- cww: similar to beq, branches if ssb1 is equal to ssb2.
- cwe: similar to bne, branches if ssb1 is not equal to ssb2.
- ko: when a register gets “knocked out,” it sets the value of the register to 0
- ss: Given a value, this instruction will subtract the value from the first register(r1) and add it to the second register(r2)
- rft: takes the register’s value(attack) and reflects it onto itself, essentially just halfing its value
- shd: This instruction compares the registers and finds the lowest value, and then it subtracts that value from both registers
- abs: This instruction is similar to shield, except it adds the lowest value to both registers instead of subtracting
- at: summons a character to help you in battle, and adds the corresponding value to the register
- sfg: increments the register value by one every time it is called.
- wnr: This instruction compares the values of ssb1 and ssb2, and stores the higher value in ssb0
- lsr: This instruction compares the values of ssb1 and ssb2, and stores the lower value in ssb0
- nocontest: sets all $t registers to 0
- pkmn: summons a pkmn to help you in battle, 90% chance it adds 1 to the register and 10% chance it adds 100
