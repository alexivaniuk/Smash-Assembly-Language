chf $t0, 5 	#ssb0 = 5
chf $t1, 7 	#ssb1 = 7

tmu $t2, $t0, $t1     #$t2 = ssb0 + ssb1 = 5 + 7 = 12

chf $t3, 3 	#$t3 = 3
cmbo $t4, $t2, $t3    #$t4 = $t2 * $t3 = 12 * 3 = 36

rft $t4 	#$t4 = $t4 / 2 = 36 / 2 = 18