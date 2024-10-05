.386P
.model flat
extern _ExitProcess@4: near
extern _WriteConsoleA@20: near
extern _ReadConsoleA@20: near
extern _GetStdHandle@4: near

.data

neg_msg		byte	'The number is negative' 
pos_msg		byte	'The number is positive'
written		dword	?
out_handle	dword	?

.code
main PROC near
_main:
	mov ecx, 1
	cmp ecx, 0
	js _negative

	mov ebx, offset pos_msg
	jmp _write_console


_negative:
	mov ebx, offset neg_msg
	
_write_console:
	; handle = GetStdHandle(-11)
	push -11
	call _GetStdHandle@4
	mov out_handle, eax

	; WriteConsole(handle, &msg[0], &written,0)
	push 0
	push offset written
	push 22
	push ebx
	push out_handle
	call _WriteConsoleA@20

	push 0
	call _ExitProcess@4

main ENDP
END
