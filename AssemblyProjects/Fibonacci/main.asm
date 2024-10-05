.386P
.model flat
extern _ExitProcess@4: near

.data

	nValue	dword 7
	prev	dword 1
	current dword 1
	next	dword 1
	i		dword 3

.code

main PROC near
_main:

	mov eax, nValue
	mov ecx, i

	cmp eax, ecx
	jl _end					;jump if n < 3

	_fibonacciLoop:
		mov ebx, 0

		add ebx, prev
		add ebx, current
		mov next, ebx		;next = current + previous
		
		mov ebx, current
		xchg prev, ebx		;previous = current
			
		mov ebx, next
		mov current, ebx	;current = next

		add ecx, 1
		cmp eax, ecx
		jge _fibonacciLoop

	_end:
		mov eax, next

	push 0
	call _ExitProcess@4

main ENDP
END