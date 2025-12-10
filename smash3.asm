chf $t0, 5 	#counter = 5
chf $t1, 0 	#$t1 = 0

Loop:
sfg $t1 	#score + 1

chf $t2, 1
fta $t0, $t0, $t2 	   # counter = counter -1

chf $t3, 0
cww $t0, $t3, End     # branches if $t0 = $t3 ($t0 = 0)

cycl Loop

End:
