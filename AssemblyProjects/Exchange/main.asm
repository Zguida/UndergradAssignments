.386P
.model flat
extern _ExitProcess@4: near
extern _WriteConsoleA@20: near
extern _ReadConsoleA@20: near
extern _GetStdHandle@4: near

.data
	number1	byte	10
	number2	byte	20
	number3	byte	30
	number4	byte	40

	out_handle	dword	?
	written		dword	?

.code
main PROC near
_main:
	
	mov ah, number1
	xchg ah, number4
	xchg number1, ah
	
	mov ah, number2
	xchg ah, number3
	xchg ah, number2

	;jmp _write_console

	_write_console:
		; handle = GetStdHandle(-11)
		push -11
		call _GetStdHandle@4
		mov out_handle, eax

		; WriteConsole(handle, &msg, , &written,0)
		push 0
		push offset written
		push 4
		push offset number1
		push out_handle
		call _WriteConsoleA@20

	call _ExitProcess@4

main ENDP
END
