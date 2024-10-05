.386P
.model flat
extern _ExitProcess@4: near
extern _WriteConsoleA@20: near
extern _ReadConsoleA@20: near
extern _GetStdHandle@4: near

.data
written		byte	'abc', 0
msg_size	word	?
out_handle	dword	?
save_value	word	?


.code
main PROC near

_main:
	push	eax
	push	ecx
	push	offset written

	call	printLine

	push	0
	call	_ExitProcess@4
main ENDP

printLine PROC near
	push	ebp

	mov		ebp, esp
	mov		ebx, [ebp + 8]
	mov		ecx, 0

	; counts string length until null
	_stringSize:
	add		ecx, 1
	add		ebx, 1
	mov		al, [ebx]
	cmp		al, 0
	jnz		_stringSize

	; handle = GetStdHandle(-11)
	push	-11
	call	_GetStdHandle@4
	mov		out_handle, eax

	; WriteConsole(handle, &msg[0], &written,0)
	push	0
	push	offset [save_value]
	push	ecx
	push	offset written
	push	out_handle

	call	_WriteConsoleA@20
	mov		eax, ecx

	pop		ebp
	ret		4

printLine ENDP
END