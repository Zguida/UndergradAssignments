.386P
.model flat
extern _ExitProcess@4: near
extern _WriteConsoleA@20: near
extern _ReadConsoleA@20: near

.data

	nValue	dword 4
	prev	dword 1
	current dword 1
	next	dword 1

.code

main PROC near
_main:

	mov ecx, nValue

	_fibonacciLoop:
		cmp ecx, 3
		jl _end

		mov ebx, 0

		add ebx, prev
		add ebx, current
		mov next, ebx		;next = current + previous
		
		mov ebx, current
		xchg prev, ebx		;previous = current
			
		mov ebx, next
		mov current, ebx	;current = next

		LOOP _fibonacciLoop

	_end:
		mov eax, next

	push 0
	call _ExitProcess@4

main ENDP
END
