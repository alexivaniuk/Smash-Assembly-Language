chf $t0, 10 	# Player 1
chf $t1, 15 	# Player 2

ss $t1, $t0, 3 	# Player 1 steals from Player 2
abs $t0, $t1 	# Adds min to both registers

at $t0 		# Player 1 summons an assist trophy
pkmn $t1 	# Player 2 summons a pokemon

wnr $t2, $t0, $t1   # compares value of player 1 and player 2 and stores in $t2
lsr $t3, $t0, $t1   # compares value of player 1 and player 2 and stores in $t3



