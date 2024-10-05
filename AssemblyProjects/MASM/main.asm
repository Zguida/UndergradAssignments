.386P
.model flat
extern _ExitProcess@4: near


.data
	nValue word 1

.code
main PROC near
_main:
	
	mov ax, nValue
	push 0
	call _ExitProcess@4

main ENDP
END
